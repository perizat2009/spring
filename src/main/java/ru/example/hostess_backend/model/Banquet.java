package ru.example.hostess_backend.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "banquets")
public class Banquet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Связь с бронированием (один к одному)
    @OneToOne
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    // Депозит
    private Double deposit;

    // Примечания к меню
    private String menuNote;

    // Список блюд в меню
    @OneToMany(mappedBy = "banquet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuItem> menuItems;
}
