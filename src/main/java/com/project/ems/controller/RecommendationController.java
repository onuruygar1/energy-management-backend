package com.project.ems.controller;

import com.project.ems.entity.Recommendation;
import com.project.ems.service.RecommendationService;
import com.project.ems.repository.RecommendationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@CrossOrigin(origins = "http://localhost:5173")
public class RecommendationController {

    private final RecommendationService recommendationService;
    private final RecommendationRepository recommendationRepository;

    public RecommendationController(RecommendationService recommendationService, RecommendationRepository recommendationRepository) {
        this.recommendationService = recommendationService;
        this.recommendationRepository = recommendationRepository;
    }

    // Onerileri Uret (Analiz Et)
    // POST http://localhost:8080/api/recommendations/generate?houseId=1
    @PostMapping("/generate")
    public String generate(@RequestParam Long houseId) {
        return recommendationService.generateRecommendations(houseId);
    }

    // Onerileri Listele (Frontend icin)
    // GET http://localhost:8080/api/recommendations/1
    @GetMapping("/{houseId}")
    public List<Recommendation> getRecommendations(@PathVariable Long houseId) {
        return recommendationRepository.findByHouseId(houseId);
    }
}
