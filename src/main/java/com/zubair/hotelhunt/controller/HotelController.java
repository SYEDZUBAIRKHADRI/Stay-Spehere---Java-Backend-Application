package com.zubair.hotelhunt.controller;

import com.zubair.hotelhunt.dto.HotelDto;
import com.zubair.hotelhunt.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/hotels")

public class HotelController {

    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<HotelDto> createNewHotel(@RequestBody HotelDto hotelDto) {
        HotelDto savedHotel = hotelService.createNewHotel(hotelDto);
        return new ResponseEntity<>(savedHotel, HttpStatus.CREATED);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<HotelDto> findHotelId(@PathVariable Long id) {
        HotelDto hotelDto = hotelService.getHotelById(id);
        return ResponseEntity.ok(hotelDto);
    }

    // GET ALL HOTELS
    @GetMapping
    public ResponseEntity<List<HotelDto>> getAllHotels() {
        List<HotelDto> hotels = hotelService.getAllHotels();
        return ResponseEntity.ok(hotels);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<HotelDto> updateHotel(@PathVariable Long id,
                                                @RequestBody HotelDto updateHotel){
        HotelDto hotelDto = hotelService.updateHotel(id,updateHotel);
        return new ResponseEntity<>(hotelDto,HttpStatus.ACCEPTED);
    }

    // PARTIAL UPDATE
    @PatchMapping("/{id}")
    public ResponseEntity<HotelDto> updateHotelPartial(
            @PathVariable Long id,
            @RequestBody HotelDto hotelDto){

        HotelDto updatedHotel = hotelService.updateHotelPartial(id, hotelDto);
        return ResponseEntity.ok(updatedHotel);
    }

    @PatchMapping(path = "/{hotelId}/activate")
    public ResponseEntity<Void> activateHotel(@PathVariable Long hotelId){
        hotelService.activateHotel(hotelId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long id){
        hotelService.deleteHotel(id);
        return ResponseEntity.noContent().build();
    }

}
