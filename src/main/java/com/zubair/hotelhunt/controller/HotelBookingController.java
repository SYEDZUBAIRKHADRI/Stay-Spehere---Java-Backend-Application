package com.zubair.hotelhunt.controller;

import com.zubair.hotelhunt.dto.BookingDto;
import com.zubair.hotelhunt.dto.BookingRequest;
import com.zubair.hotelhunt.dto.GuestDto;
import com.zubair.hotelhunt.service.BookingService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor

public class HotelBookingController {

    private final BookingService bookingService;

@PostMapping("/init")
    public ResponseEntity<BookingDto> initializeBooking(@RequestBody BookingRequest createBooking){

    return ResponseEntity.ok(bookingService.initializeNewBooking(createBooking));
}

    @PostMapping("/{bookingId}/addGuest")
    public ResponseEntity<BookingDto> addGuests(
            @PathVariable Long bookingId,
            @RequestBody List<GuestDto> guestDtoList) {

        return ResponseEntity.ok(
                bookingService.addGuests(bookingId, guestDtoList));
    }
}

