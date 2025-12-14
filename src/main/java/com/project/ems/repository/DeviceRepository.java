package com.project.ems.repository;

import com.project.ems.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DeviceRepository extends JpaRepository<Device, Long> {
    // Bir evdeki tum cihazlari bulmak icin ozel bir metod:
    List<Device> findByHouseId(Long houseId);
}
