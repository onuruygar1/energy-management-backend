package com.project.ems.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "recommendations")
@Data
public class Recommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // Örn: "SHIFT_LOAD" (Yük kaydırma), "EFFICIENCY"
    private String message; // Kullanıcıya mesaj
    private Double potentialSavingCost; // Ne kadar kâr eder?
    private LocalDateTime createdAt; // Öneri ne zaman üretildi?

    @ManyToOne
    @JoinColumn(name = "house_id")
    private House house;
}
