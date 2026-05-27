package com.zubair.hotelhunt.service;

import com.zubair.hotelhunt.dto.HotelDto;
import com.zubair.hotelhunt.dto.HotelInfoDto;

import java.util.List;

public interface HotelService {

    public HotelDto createNewHotel(HotelDto hotelDto);

    public List<HotelDto> getAllHotels();

    public HotelDto getHotelById(Long id);

    void deleteHotel(Long id);

    HotelDto updateHotel(Long id, HotelDto updateHotel);

    HotelDto updateHotelPartial(Long id, HotelDto hotelDto);

    void activateHotel(Long hotelId);

    HotelInfoDto getHotelInfoById(Long hotelid);
}
