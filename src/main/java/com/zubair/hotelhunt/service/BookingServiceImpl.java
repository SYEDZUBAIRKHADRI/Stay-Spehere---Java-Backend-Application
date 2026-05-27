package com.zubair.hotelhunt.service;

import com.zubair.hotelhunt.dto.BookingDto;
import com.zubair.hotelhunt.dto.BookingRequest;
import com.zubair.hotelhunt.dto.GuestDto;
import com.zubair.hotelhunt.entities.*;
import com.zubair.hotelhunt.exception.ResourceNotFoundException;
import com.zubair.hotelhunt.repository.BookingRepository;
import com.zubair.hotelhunt.repository.HotelRepository;
import com.zubair.hotelhunt.repository.InventoryRepository;
import com.zubair.hotelhunt.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService{

    private final BookingRepository bookingRepository;
    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;
    private final InventoryRepository inventoryRepository;
    private final ModelMapper mapper;

    @Override
    @Transactional
    public BookingDto initializeNewBooking(BookingRequest createBooking) {

        Hotel hotel = hotelRepository.findById(createBooking.getHotelId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Hotel not found with id " + createBooking.getHotelId()));

        Room room = roomRepository.findById(createBooking.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Room not found with id " + createBooking.getRoomId()));

        LocalDate lastNight = createBooking.getCheckOutDay().minusDays(1);
        List<Inventory> inventoryList =
                inventoryRepository.findAndLockAvailableInventory(
                        room.getId(),
                        createBooking.getCheckInDay(),
                        lastNight,
                        createBooking.getRoomsCount());



        long daysCount = ChronoUnit.DAYS.between(
                createBooking.getCheckInDay(),
                createBooking.getCheckOutDay());

        if (inventoryList.size() != daysCount) {
            throw new IllegalStateException("Room is not available for this Period");
        }

        // update inventory  by using rooms Available
        for (Inventory inventory : inventoryList) {
            inventory.setReservedCount(
                    inventory.getReservedCount() + createBooking.getRoomsCount());
        }

        inventoryRepository.saveAll(inventoryList);


        Booking booking = Booking.builder()
                .bookingStatus(BookingStatus.RESERVED)
                .hotel(hotel)
                .room(room)
                .roomCount(createBooking.getRoomsCount()) // ⭐ important
                .checkinDate(createBooking.getCheckInDay())
                .checkoutDate(createBooking.getCheckOutDay())
                .user(getCurrentUser())
                .amount(BigDecimal.TEN)
                .build();

        booking = bookingRepository.save(booking);

        return mapper.map(booking, BookingDto.class);
    }

    @Override
    @Transactional
    public BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Booking not found with id " + bookingId));

        if (hasBookingExpired(booking)) {
            throw new IllegalStateException("Your booking has expired");
        }

        if (booking.getBookingStatus() != BookingStatus.RESERVED) {
            throw new IllegalStateException("Booking is not in RESERVED state");
        }

        for (GuestDto guestDto : guestDtoList) {

            Guest guest = mapper.map(guestDto, Guest.class);

            guest.setUser(getCurrentUser());

            booking.getGuests().add(guest);

        }
        booking.setBookingStatus(BookingStatus.GUESTS_ADDED);
        // ✅ save booking (cascade saves guests)
        booking = bookingRepository.save(booking);

        return mapper.map(booking, BookingDto.class);
    }




    public boolean hasBookingExpired(Booking bookingExpired){
        // check give 10 Min time for booking, if time expired stop booking
        return bookingExpired.getCreatedAt().plusMinutes(10).isBefore(LocalDateTime.now());
    }

    public User getCurrentUser(){
        User user = new User();
        user.setId(1L);
        return user;
    }
}
