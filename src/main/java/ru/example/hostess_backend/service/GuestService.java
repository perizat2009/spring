package ru.example.hostess_backend.service;

import ru.example.hostess_backend.model.Guest;
import ru.example.hostess_backend.repository.GuestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GuestService {

    private final GuestRepository guestRepository;

    // Получить всех гостей
    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }

    // Найти гостя по ID
    public Guest getGuestById(Long id) {
        return guestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Гость не найден с ID: " + id));
    }

    // Поиск гостей по имени (для поиска при создании брони)
    public List<Guest> searchByName(String name) {
        return guestRepository.findByNameContainingIgnoreCase(name);
    }

    // Поиск по телефону
    public List<Guest> searchByPhone(String phone) {
        return guestRepository.findByPhoneContaining(phone);
    }

    // Создать нового гостя
    public Guest createGuest(Guest guest) {
        return guestRepository.save(guest);
    }

    // Обновить гостя
    public Guest updateGuest(Long id, Guest updatedGuest) {
        Guest existing = getGuestById(id);
        existing.setName(updatedGuest.getName());
        existing.setSurname(updatedGuest.getSurname());
        existing.setPhone(updatedGuest.getPhone());
        existing.setComment(updatedGuest.getComment());
        return guestRepository.save(existing);
    }

    // Удалить гостя
    public void deleteGuest(Long id) {
        guestRepository.deleteById(id);
    }
}
