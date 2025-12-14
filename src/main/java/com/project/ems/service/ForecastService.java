package com.project.ems.service;

import com.project.ems.entity.Forecast;
import com.project.ems.entity.House;
import com.project.ems.repository.EnergyConsumptionRepository;
import com.project.ems.repository.ForecastRepository;
import com.project.ems.repository.HouseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ForecastService {

    private final EnergyConsumptionRepository consumptionRepository;
    private final ForecastRepository forecastRepository;
    private final HouseRepository houseRepository;

    public ForecastService(EnergyConsumptionRepository consumptionRepository, ForecastRepository forecastRepository, HouseRepository houseRepository) {
        this.consumptionRepository = consumptionRepository;
        this.forecastRepository = forecastRepository;
        this.houseRepository = houseRepository;
    }

    public String generateForecast(Long houseId) {
        House house = houseRepository.findById(houseId).orElseThrow();

        // Tahminler yarin icin uretilecek (Su anki zamandan bir sonraki gunun baslangici)
        LocalDateTime tomorrowStart = LocalDateTime.now().truncatedTo(ChronoUnit.DAYS).plusDays(1);

        System.out.println("Tahmin hesaplaniyor: " + houseId + " icin...");

        // Yarin 00:00'dan 23:00'a kadar saat saat don
        for (int i = 0; i < 24; i++) {
            LocalDateTime targetTime = tomorrowStart.plusHours(i);

            // Gecmis verileri cek (1 saatlik araliklarla)
            // 1. Dün ayni saat
            Double yesterday = getConsumption(houseId, targetTime.minusDays(1));
            // 2. Iki gun once ayni saat
            Double twoDaysAgo = getConsumption(houseId, targetTime.minusDays(2));
            // 3. Gecen hafta ayni saat
            Double lastWeek = getConsumption(houseId, targetTime.minusDays(7));

            // Formul: Agirlikli Ortalama
            double prediction = (yesterday * 0.5) + (twoDaysAgo * 0.3) + (lastWeek * 0.2);

            // Veritabanina kaydet
            Forecast forecast = new Forecast();
            forecast.setHouse(house);
            forecast.setTargetTime(targetTime);
            forecast.setPredictedTotalKwh(prediction);
            forecastRepository.save(forecast);
        }

        return "Yarin icin 24 saatlik tahmin olusturuldu!";
    }

    // Yardimci metod: Null kontrolu yaparak veri ceker
    private Double getConsumption(Long houseId, LocalDateTime time) {
        // O saatin basi (00:00) ile sonu (00:59) arasina bakar
        Double val = consumptionRepository.findTotalConsumptionByHouseAndDate(
                houseId,
                time,
                time.plusMinutes(59)
        );
        return val != null ? val : 0.0; // Veri yoksa 0 dondur
    }
}
