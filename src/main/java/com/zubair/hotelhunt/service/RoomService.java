package com.zubair.hotelhunt.service;

import com.zubair.hotelhunt.dto.RoomDto;

import java.util.List;

public interface RoomService {

    RoomDto createNewRoom(Long hotelId, RoomDto roomDto);

    void deleteRoom(Long roomId);

    RoomDto updateRoomPartial(Long roomId, RoomDto roomDto);

    RoomDto updateRoom(Long roomId, RoomDto roomDto);

    List<RoomDto> getAllRoomsInHotel(Long hotelId);

    RoomDto getRoomById(Long roomId);

}
