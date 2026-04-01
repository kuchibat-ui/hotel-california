package com.academy.hotel.hotelbookingfx.service;

import com.academy.hotel.hotelbookingfx.model.Booking;
import com.academy.hotel.hotelbookingfx.model.Client;
import com.academy.hotel.hotelbookingfx.model.Room;
import com.academy.hotel.hotelbookingfx.repository.BookingRepository;
import com.academy.hotel.hotelbookingfx.repository.ClientRepository;
import com.academy.hotel.hotelbookingfx.repository.RoomRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class BookingService {

    private BookingRepository bookingRepository;
    private ClientRepository clientRepository;
    private RoomRepository roomRepository;
    private RoomService roomService;

    public BookingService() {
        this.bookingRepository = new BookingRepository();
    }

    static int guestCount = 0;


    /**
     * ДОБАВЛЕНИЕ НОВОГО БРОНИРОВАНИЯ     *
     * @param client
     * @param room
     * @param checkIn
     * @param checkOut
     * @return Booking
     */
    public Booking addBooking(Client client, Room room, LocalDate checkIn, LocalDate checkOut) {
        if (clientRepository.isPresent(client)) {
            if (roomRepository.isPresent(room)) {
                Booking booking = new Booking(client, room, checkIn, checkOut, guestCount++);
                bookingRepository.save(booking);
                roomService.changeRoomStatus(room.getId(), "Забронирован");
            }
            System.out.println("такой комнаты нет в гостинице");
            return null;
        }
        System.out.println("такого клиента нет в базе");
        return null;
    }

    /**
     * ПОИСК БРОНИРОВАНИЯ ПО ID
     * @param roomId
     * @return booking
     */
    public Optional<Booking> serachById(int roomId) {
        return bookingRepository.findById(roomId);
    }


    /**
     * ПО ОКАНЧАНИЮ СРОКА ПРОЖИВАНИЯ -- КОМНАТА МЕНЯЕТ СТАТУС И УДАЛЯЕТСЯ БРОНИРОВАНИЕ
     * @param booking
     * @return
     */
    public void completeBooking(Booking booking) {
        if (booking.getCheckOutDate().equals(LocalDate.now())) {
            System.out.println("Клиент выезжает по причине оканчания срока");
            roomService.changeRoomStatus(booking.getRoom().getId(), "Свободна");
            bookingRepository.delete(booking.getRoom().getId());
        }
    }


    public void canceledBooking(int id){
        if(bookingRepository.cancelBooking(id)){
            System.out.println("бронирование успешно отменено");
        }
        System.out.println("в отмене отказано");
    }
}
