package com.project.ems.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "forecasts")
@Data
public class Forecast {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime targetTime; // Tahmin edilen saat
    private Double predictedTotalKwh; // Tahmin edilen tüketim

    @ManyToOne
    @JoinColumn(name = "house_id")
    private House house;
}
