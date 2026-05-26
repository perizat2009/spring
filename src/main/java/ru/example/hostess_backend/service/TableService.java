package ru.example.hostess_backend.service;

import ru.example.hostess_backend.model.Reservation;
import ru.example.hostess_backend.model.RestaurantTable;
import ru.example.hostess_backend.repository.ReservationRepository;
import ru.example.hostess_backend.repository.TableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TableService {

    private final TableRepository tableRepository;
    private final ReservationRepository reservationRepository;

    // Получить все столы
    public List<RestaurantTable> getAllTables() {
        return tableRepository.findAll();
    }

    // Получить стол по ID
    public RestaurantTable getTableById(Long id) {
        return tableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Стол не найден с ID: " + id));
    }

    // Создать стол
    public RestaurantTable createTable(RestaurantTable table) {
        return tableRepository.save(table);
    }

    // Удалить стол
    public void deleteTable(Long id) {
        tableRepository.deleteById(id);
    }

    // Получить свободные столы на дату и время
    public List<RestaurantTable> getAvailableTables(LocalDate date, LocalTime timeStart, Integer durationHours, Integer guestsCount) {
        List<RestaurantTable> allTables = tableRepository.findByCapacityGreaterThanEqual(guestsCount);

        return allTables.stream()
                .filter(table -> isTableAvailable(table, date, timeStart, durationHours))
                .collect(Collectors.toList());
    }

    // Проверка: свободен ли стол в указанное время
    public boolean isTableAvailable(RestaurantTable table, LocalDate date, LocalTime timeStart, Integer durationHours) {
        List<Reservation> reservations = reservationRepository.findByDateAndTable(date, table);
        LocalTime timeEnd = timeStart.plusHours(durationHours);

        for (Reservation r : reservations) {
            // Пропускаем отменённые брони
            if (r.getStatus() == Reservation.ReservationStatus.CANCELLED) continue;

            LocalTime rStart = r.getTimeStart();
            LocalTime rEnd = rStart.plusHours(r.getDurationHours());

            // Проверяем пересечение времени
            boolean overlaps = timeStart.isBefore(rEnd) && timeEnd.isAfter(rStart);
            if (overlaps) return false;
        }
        return true;
    }
}
