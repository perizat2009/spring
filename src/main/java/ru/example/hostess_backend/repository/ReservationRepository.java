package ru.example.hostess_backend.repository;

import ru.example.hostess_backend.model.Reservation;
import ru.example.hostess_backend.model.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Все брони на конкретную дату (для главной страницы списка)
    List<Reservation> findByDate(LocalDate date);

    // Брони на дату по типу (RESERVE или BANQUET)
    List<Reservation> findByDateAndType(LocalDate date, Reservation.ReservationType type);

    // Брони на дату для конкретного стола (для проверки занятости)
    List<Reservation> findByDateAndTable(LocalDate date, RestaurantTable table);

    // Только активные брони на дату
    List<Reservation> findByDateAndStatusNot(LocalDate date, Reservation.ReservationStatus status);
}
