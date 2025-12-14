package com.project.ems.repository;

import com.project.ems.entity.Forecast;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ForecastRepository extends JpaRepository<Forecast, Long> {
    List<Forecast> findByHouseId(Long houseId);
}