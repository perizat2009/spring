package ru.example.hostess_backend.repository;

import ru.example.hostess_backend.model.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TableRepository extends JpaRepository<RestaurantTable, Long> {

    // Поиск столов по вместимости (не меньше нужного количества гостей)
    List<RestaurantTable> findByCapacityGreaterThanEqual(Integer capacity);

    // Поиск по залу
    List<RestaurantTable> findByHallName(String hallName);
}
