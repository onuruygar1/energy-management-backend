package com.project.ems.service;

import com.project.ems.entity.Device;
import com.project.ems.entity.EnergyConsumption;
import com.project.ems.entity.House;
import com.project.ems.repository.DeviceRepository;
import com.project.ems.repository.EnergyConsumptionRepository;
import com.project.ems.repository.HouseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class SimulationService {

    private final HouseRepository houseRepository;
    private final DeviceRepository deviceRepository;
    private final EnergyConsumptionRepository consumptionRepository;
    private final Random random = new Random();

    public SimulationService(HouseRepository houseRepository, DeviceRepository deviceRepository, EnergyConsumptionRepository consumptionRepository) {
        this.houseRepository = houseRepository;
        this.deviceRepository = deviceRepository;
        this.consumptionRepository = consumptionRepository;
    }

    // Bu metod cagirildiginda belirtilen ev icin gecmise donuk veri uretir
    public String simulateHistory(Long houseId, int daysBack) {
        House house = houseRepository.findById(houseId).orElseThrow();
        List<Device> devices = deviceRepository.findByHouseId(houseId);

        LocalDateTime startTime = LocalDateTime.now().minusDays(daysBack);
        int totalHours = daysBack * 24;

        System.out.println("Simulasyon baslatiliyor: " + houseId + " nolu ev icin...");

        for (int i = 0; i < totalHours; i++) {
            LocalDateTime currentHour = startTime.plusHours(i);

            for (Device device : devices) {
                double kwh = 0.0;

                // Cihaz tipine gore harcama mantigi
                if ("COOLING".equals(device.getType())) {
                    // Buzdolabi: Surekli calisir, az harcar (0.05 - 0.15 kWh arasi)
                    kwh = 0.05 + (0.10 * random.nextDouble());
                }
                else if ("HVAC".equals(device.getType())) {
                    // Klima: Hava sicakligina gore calisir (Basitce saat 12-16 arasi cok yaksin)
                    int hour = currentHour.getHour();
                    if (hour >= 12 && hour <= 16) {
                        kwh = 1.5 + (0.5 * random.nextDouble()); // Cok yakiyor
                    } else {
                        kwh = 0.1; // Bekleme modu
                    }
                }
                else if ("WASHING".equals(device.getType())) {
                    // Camasir Makinesi: Rastgele zamanlarda calisir (Genelde aksamlari)
                    int hour = currentHour.getHour();
                    boolean isEvening = hour > 18 && hour < 22;
                    // Eger aksamsa %30 ihtimalle calissin, degilse %1 ihtimalle
                    if ((isEvening && random.nextDouble() < 0.3) || random.nextDouble() < 0.01) {
                        kwh = 1.2 + (0.3 * random.nextDouble()); // Calisiyor
                    } else {
                        kwh = 0.0; // Kapali
                    }
                }

                // Veriyi kaydet (Sifir degilse)
                if (kwh > 0.0) {
                    EnergyConsumption log = new EnergyConsumption();
                    log.setDevice(device);
                    log.setTimestamp(currentHour);
                    log.setKwhValue(kwh);
                    consumptionRepository.save(log);
                }
            }
        }

        return daysBack + " gunluk veri basariyla uretildi!";
    }
}
