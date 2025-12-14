package com.project.ems;

import com.project.ems.entity.*;
import com.project.ems.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final HouseRepository houseRepository;
    private final DeviceRepository deviceRepository;
    private final TariffRepository tariffRepository;

    public DataInitializer(UserRepository userRepository, HouseRepository houseRepository, DeviceRepository deviceRepository, TariffRepository tariffRepository) {
        this.userRepository = userRepository;
        this.houseRepository = houseRepository;
        this.deviceRepository = deviceRepository;
        this.tariffRepository = tariffRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Eger veritabani bossa ornek veri ekle
        if (userRepository.count() == 0) {
            // 1. Kullanici Olustur
            User user = new User();
            user.setUsername("demo_user");
            user.setEmail("demo@example.com");
            userRepository.save(user);

            // 2. Ev Olustur
            House house = new House();
            house.setRegion("Istanbul");
            house.setGridLimitKw(5.0);
            house.setUser(user);
            houseRepository.save(house);

            // 3. Cihazlari Ekle
            // Buzdolabi (Surekli calisir, kaydirilamaz)
            Device fridge = new Device();
            fridge.setName("Buzdolabi");
            fridge.setType("COOLING");
            fridge.setRatedPowerWatts(150.0);
            fridge.setIsShiftable(false);
            fridge.setHouse(house);
            deviceRepository.save(fridge);

            // Camasir Makinesi (Kaydirilabilir)
            Device washer = new Device();
            washer.setName("Camasir Makinesi");
            washer.setType("WASHING");
            washer.setRatedPowerWatts(2000.0);
            washer.setIsShiftable(true);
            washer.setHouse(house);
            deviceRepository.save(washer);

            // Klima
            Device ac = new Device();
            ac.setName("Salon Klimasi");
            ac.setType("HVAC");
            ac.setRatedPowerWatts(1800.0);
            ac.setIsShiftable(false);
            ac.setHouse(house);
            deviceRepository.save(ac);

            // 4. Tarifeleri Ekle (Basitce)
            // Gunduz (Ucuz): 06:00 - 17:00
            Tariff day = new Tariff();
            day.setStartHour(6);
            day.setEndHour(17);
            day.setPricePerKwh(1.5); // TL
            tariffRepository.save(day);

            // Aksam (Pahali - Peak): 17:00 - 22:00
            Tariff peak = new Tariff();
            peak.setStartHour(17);
            peak.setEndHour(22);
            peak.setPricePerKwh(2.5); // TL
            tariffRepository.save(peak);

            // Gece (En Ucuz): 22:00 - 06:00
            Tariff night = new Tariff();
            night.setStartHour(22);
            night.setEndHour(6);
            night.setPricePerKwh(0.8); // TL
            tariffRepository.save(night);

            System.out.println("--- ORNEK VERILER YUKLENDI ---");
        }
    }
}
