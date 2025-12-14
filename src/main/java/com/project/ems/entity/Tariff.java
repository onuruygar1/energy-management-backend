package com.project.ems.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tariffs")
@Data
public class Tariff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer startHour; // Başlangıç saati (Örn: 17)
    private Integer endHour;   // Bitiş saati (Örn: 22)
    private Double pricePerKwh; // Bu saatler arası fiyatı (TL)
}
