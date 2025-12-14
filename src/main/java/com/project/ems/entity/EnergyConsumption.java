package com.project.ems.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "energy_consumption")
@Data
public class EnergyConsumption {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp; // Hangi tarih ve saat?
    private Double kwhValue; // Kaç kWh yaktı?

    // İLİŞKİ: Bu tüketim hangi cihaza ait?
    @ManyToOne
    @JoinColumn(name = "device_id")
    private Device device;
}
