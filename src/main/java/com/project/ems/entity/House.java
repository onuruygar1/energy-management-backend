package com.project.ems.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "houses")
@Data
public class House {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String region; // Ornegin: "Ankara", "Istanbul"

    private Double gridLimitKw; // Evin sebekeden cekebilecegi maks guc (Orn: 5.0 kW)

    // ILISKI: Her evin bir sahibi vardir.
    // One-to-One (Bire Bir) iliski kuruyoruz.
    @OneToOne
    @JoinColumn(name = "user_id") // Veritabaninda 'user_id' diye bir kolon acip baglayacak
    private User user;
}
