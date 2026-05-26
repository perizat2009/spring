package ru.example.hostess_backend.controller;

import ru.example.hostess_backend.model.Banquet;
import ru.example.hostess_backend.service.BanquetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/banquets")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class BanquetController {

    private final BanquetService banquetService;

    // Получить все банкеты
    @GetMapping
    public List<Banquet> getAllBanquets() {
        return banquetService.getAllBanquets();
    }

    // Получить банкет по ID
    @GetMapping("/{id}")
    public ResponseEntity<Banquet> getBanquetById(@PathVariable Long id) {
        return ResponseEntity.ok(banquetService.getBanquetById(id));
    }

    // Получить банкет по ID брони
    @GetMapping("/by-reservation/{reservationId}")
    public ResponseEntity<Banquet> getBanquetByReservationId(@PathVariable Long reservationId) {
        return ResponseEntity.ok(banquetService.getBanquetByReservationId(reservationId));
    }

    // Создать банкет
    @PostMapping
    public ResponseEntity<Banquet> createBanquet(
            @RequestParam Long reservationId,
            @RequestBody Banquet banquet) {
        return ResponseEntity.ok(banquetService.createBanquet(reservationId, banquet));
    }

    // Обновить банкет
    @PutMapping("/{id}")
    public ResponseEntity<Banquet> updateBanquet(
            @PathVariable Long id,
            @RequestBody Banquet banquet) {
        return ResponseEntity.ok(banquetService.updateBanquet(id, banquet));
    }

    // Удалить банкет
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBanquet(@PathVariable Long id) {
        banquetService.deleteBanquet(id);
        return ResponseEntity.noContent().build();
    }
}
