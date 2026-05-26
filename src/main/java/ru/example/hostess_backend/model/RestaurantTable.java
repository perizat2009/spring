package ru.example.hostess_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tables")
public class RestaurantTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Номер стола (16, 18, 23, 26)
    @Column(nullable = false, unique = true)
    private Integer number;

    // Вместимость стола
    @Column(nullable = false)
    private Integer capacity;

    // Название зала ("Основной зал", "VIP")
    private String hallName;
}
