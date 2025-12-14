package com.project.ems.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "devices")
@Data
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // Örn: "Salon Klimasi"
    private String type; // Örn: "COOLING", "WASHING"
    private Double ratedPowerWatts; // Harcadığı güç (Örn: 2000.0)
    private Boolean isShiftable; // Saati kaydırılabilir mi? (Çamaşır makinesi: Evet, Buzdolabı: Hayır)

    // İLİŞKİ: Bir cihaz bir eve aittir.
    @ManyToOne
    @JoinColumn(name = "house_id")
    private House house;
}
