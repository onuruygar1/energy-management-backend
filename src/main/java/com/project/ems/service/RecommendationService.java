package com.project.ems.service;

import com.project.ems.entity.Forecast;
import com.project.ems.entity.Recommendation;
import com.project.ems.entity.Tariff;
import com.project.ems.repository.ForecastRepository;
import com.project.ems.repository.RecommendationRepository;
import com.project.ems.repository.TariffRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RecommendationService {

    private final ForecastRepository forecastRepository;
    private final TariffRepository tariffRepository;
    private final RecommendationRepository recommendationRepository;

    public RecommendationService(ForecastRepository forecastRepository, TariffRepository tariffRepository, RecommendationRepository recommendationRepository) {
        this.forecastRepository = forecastRepository;
        this.tariffRepository = tariffRepository;
        this.recommendationRepository = recommendationRepository;
    }

    public String generateRecommendations(Long houseId) {
        // 1. Yarin icin uretilen tahminleri getir
        List<Forecast> forecasts = forecastRepository.findByHouseId(houseId);

        // 2. Elektrik tarifelerini getir
        List<Tariff> tariffs = tariffRepository.findAll();

        int recCount = 0;

        for (Forecast forecast : forecasts) {
            int hour = forecast.getTargetTime().getHour();
            double predictedKwh = forecast.getPredictedTotalKwh();

            // O saatteki elektrik fiyatini bul
            double currentPrice = findPriceAtHour(tariffs, hour);

            // KURAL 1: Eger saat PAHALI (Peak) ise ve tuketim YUKSEK ise uyar
            if (currentPrice > 1.0 && predictedKwh > 2.0) {
                Recommendation rec = new Recommendation();
                rec.setHouse(forecast.getHouse());
                rec.setType("SHIFT_LOAD"); // Yuku kaydir
                rec.setCreatedAt(LocalDateTime.now());

                // Mesaj
                rec.setMessage("Yarin saat " + hour + ":00 civarinda yuksek tuketim ("
                        + String.format("%.2f", predictedKwh) + " kWh) gorunuyor. "
                        + "Bu saatte elektrik pahali (" + currentPrice + " TL).");

                // Tasarruf Hesabi: Gece tarifesi (0.8 TL) ile kiyasla
                double nightPrice = 0.8;
                double saving = (currentPrice - nightPrice) * predictedKwh;
                rec.setPotentialSavingCost(saving);

                recommendationRepository.save(rec);
                recCount++;
            }
        }

        return recCount + " adet tasarruf onerisi olusturuldu!";
    }

    // Yardimci Metod: Saate gore fiyati bulur
    private double findPriceAtHour(List<Tariff> tariffs, int hour) {
        for (Tariff t : tariffs) {
            // Gece tarifesi (22 - 06 arasi) ozel durum
            if (t.getStartHour() > t.getEndHour()) {
                if (hour >= t.getStartHour() || hour < t.getEndHour()) return t.getPricePerKwh();
            }
            // Gunduz tarifeleri
            else {
                if (hour >= t.getStartHour() && hour < t.getEndHour()) return t.getPricePerKwh();
            }
        }
        return 1.0; // Varsayilan fiyat
    }
}
