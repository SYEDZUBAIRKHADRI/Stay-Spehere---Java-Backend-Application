package com.zubair.hotelhunt.controller;

import com.zubair.hotelhunt.dto.HotelDto;
import com.zubair.hotelhunt.dto.HotelInfoDto;
import com.zubair.hotelhunt.dto.HotelSearchRequest;
import com.zubair.hotelhunt.repository.InventoryRepository;
import com.zubair.hotelhunt.service.HotelService;
import com.zubair.hotelhunt.service.InventoryService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/hotels")
@RestController
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @PostMapping("/search")
    public ResponseEntity<Page<HotelDto>> searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest) {

        Page<HotelDto> hotels = inventoryService.searchHotels(hotelSearchRequest);

        return ResponseEntity.ok(hotels);
    }

    @GetMapping(path = "/{hotelid}/info")
    public ResponseEntity<HotelInfoDto> getAllHotelInfo(@PathVariable Long hotelid){
        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelid));
    }

}