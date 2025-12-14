package com.project.ems.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity // Bu sinifin bir veritabani tablosu oldugunu soyler
@Table(name = "users") // Tablonun adi veritabaninda 'users' olacak
@Data // Lombok: Getter, Setter, toString metodlarini otomatik yazar
public class User {

    @Id // Bu alan Primary Key (Birincil Anahtar) olacak
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID'ler 1, 2, 3 diye otomatik artacak
    private Long id;

    @Column(unique = true) // Ayni kullanici adiyla ikinci kisi kayit olamaz
    private String username;

    private String email;

    // Bir kullanicinin sadece bir evi olabilir (Proje kurali)
    // Bu iliskiyi House tablosunu yazinca buraya ekleyecegiz.
}
