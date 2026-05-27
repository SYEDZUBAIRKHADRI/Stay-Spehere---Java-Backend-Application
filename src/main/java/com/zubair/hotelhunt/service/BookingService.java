package com.zubair.hotelhunt.service;

import com.zubair.hotelhunt.dto.BookingDto;
import com.zubair.hotelhunt.dto.BookingRequest;
import com.zubair.hotelhunt.dto.GuestDto;

import java.util.List;

public interface BookingService {

    BookingDto initializeNewBooking(BookingRequest createBooking);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);
}
