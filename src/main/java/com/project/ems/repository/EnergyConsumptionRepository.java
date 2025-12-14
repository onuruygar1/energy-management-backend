package com.project.ems.repository;

import com.project.ems.entity.EnergyConsumption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface EnergyConsumptionRepository extends JpaRepository<EnergyConsumption, Long> {

    // Mevcut metodun kalsin...
    List<EnergyConsumption> findByDeviceIdAndTimestampBetween(Long deviceId, LocalDateTime start, LocalDateTime end);

    // YENI EKLEME:
    // Bir evin tum cihazlarinin belirli bir saat araligindaki toplam tuketimini topla
    @Query("SELECT SUM(e.kwhValue) FROM EnergyConsumption e JOIN e.device d WHERE d.house.id = :houseId AND e.timestamp BETWEEN :start AND :end")
    Double findTotalConsumptionByHouseAndDate(@Param("houseId") Long houseId, @Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
