package com.academy.hotel.hotelbookingfx.repository;

import com.academy.hotel.hotelbookingfx.model.Booking;
import com.academy.hotel.hotelbookingfx.model.Room;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BookingRepository {
    private List<Booking> bookings = new ArrayList<>();
    RoomRepository roomRepository;

    public Booking save(Booking booking) {
        bookings.add(booking);
        System.out.println("Создано успешное бронирование");
        return booking;
    }

    public Optional<Booking> findById(int id) {
        return bookings.stream().filter(booking -> booking.getId() == id).findFirst();
    }

    public List<Booking> findAll() {
        return new ArrayList<>(bookings);
    }

    public List<Booking> findClientId(int clientId) {
        return bookings.stream().filter(booking -> booking.getClient().getId() == clientId).collect(Collectors.toList());
    }

    public List<Booking> findActiveBooking() {
        return bookings.stream().filter(booking -> booking.getStatus().equals("Активно")).collect(Collectors.toList());
    }

    // Список активных бронирований на определённую дату
    public List<Booking> findBookingForDate(LocalDate date) {
        return bookings.stream()
                .filter(booking -> booking.getStatus().equals("Активно"))
                .filter(booking -> !date.isBefore(booking.getCheckInDate()) && !date.isAfter(booking.getCheckOutDate()))
                .collect(Collectors.toList());
    }

    // Узнать список доступных бронирований на какую-то дату
    public List<Booking> isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut) {
        if (roomRepository.isPresent(room)) {
            return bookings.stream()
                    .filter(booking -> booking.getRoom().getStatus().equals("Свободен"))
                    .filter(booking -> booking.getCheckInDate().isAfter(checkOut) && booking.getCheckOutDate().isBefore(checkIn))
                    .collect(Collectors.toList());
        }
        return null;
    }


    public boolean cancelBooking(int id) {
        Optional<Booking> bookingOpt = findById(id);
        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            booking.cancel();
            return true;
        }
        return false;
    }

    public boolean delete(int id) {
        return bookings.removeIf(booking -> booking.getId() == id);
    }

    public void clear() {
        bookings.clear();
    }
}
