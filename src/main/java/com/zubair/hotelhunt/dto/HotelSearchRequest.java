package com.zubair.hotelhunt.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class HotelSearchRequest {

    private String city;
    private LocalDate startDay;
    private LocalDate endDay;
    private Integer roomsCount;

    private int page=0;
    private int page_size=10;
}
