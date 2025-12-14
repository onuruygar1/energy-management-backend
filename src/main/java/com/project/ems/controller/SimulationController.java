package com.project.ems.controller;

import com.project.ems.service.SimulationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulation")
@CrossOrigin(origins = "http://localhost:5173")
public class SimulationController {

    private final SimulationService simulationService;
git in
    public SimulationController(SimulationService simulationService) {
        this.simulationService = simulationService;
    }

    // Tarayicidan su adrese gidince calisacak:
    // http://localhost:8080/api/simulation/start?houseId=1
    @PostMapping("/start")
    public String startSimulation(@RequestParam Long houseId) {
        // Varsayilan olarak 30 gunluk veri uretelim
        return simulationService.simulateHistory(houseId, 30);
    }
}
