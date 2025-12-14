package com.project.ems.controller;

import com.project.ems.service.ForecastService;
import com.project.ems.entity.Forecast;
import com.project.ems.repository.ForecastRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/forecast")
@CrossOrigin(origins = "http://localhost:5173")
public class ForecastController {

    private final ForecastService forecastService;
    private final ForecastRepository forecastRepository;

    public ForecastController(ForecastService forecastService, ForecastRepository forecastRepository) {
        this.forecastService = forecastService;
        this.forecastRepository = forecastRepository;
    }

    // Tahmin motorunu calistir
    // POST http://localhost:8080/api/forecast/generate?houseId=1
    @PostMapping("/generate")
    public String generate(@RequestParam Long houseId) {
        return forecastService.generateForecast(houseId);
    }

    // Tahminleri goruntule
    // GET http://localhost:8080/api/forecast/1
    @GetMapping("/{houseId}")
    public List<Forecast> getForecasts(@PathVariable Long houseId) {
        return forecastRepository.findByHouseId(houseId);
    }
}