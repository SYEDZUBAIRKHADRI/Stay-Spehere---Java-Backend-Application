package com.zubair.hotelhunt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class BookingRequest {

    private Long hotelId;
    private Long roomId;
    private LocalDate checkInDay;
    private LocalDate checkOutDay;
    private Integer roomsCount;

}
