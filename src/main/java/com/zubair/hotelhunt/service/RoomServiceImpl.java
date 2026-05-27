package com.zubair.hotelhunt.service;

import com.zubair.hotelhunt.dto.RoomDto;
import com.zubair.hotelhunt.entities.Hotel;
import com.zubair.hotelhunt.entities.Room;
import com.zubair.hotelhunt.exception.ResourceNotFoundException;
import com.zubair.hotelhunt.repository.HotelRepository;
import com.zubair.hotelhunt.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;
    private final ModelMapper modelMapper;


    @Override
    public RoomDto createNewRoom(Long hotelId, RoomDto roomDto) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel); // creating a room inside Hotel

        Room savedRoom = roomRepository.save(room);

        //create Inventory as soon as Hotel is created and Hotel is active
        if(hotel.getActive()){
            inventoryService.initializeRoomForAYear(room);
        }
        return modelMapper.map(savedRoom, RoomDto.class);
    }

    @Override
    public RoomDto getRoomById(Long roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    public List<RoomDto> getAllRoomsInHotel(Long hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(()-> new ResourceNotFoundException("No hotel found"));

        return hotel.getRooms()
        .stream()
                .map(room -> modelMapper.map(room, RoomDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoomDto updateRoom(Long roomId, RoomDto roomDto) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        modelMapper.map(roomDto, room);
        room.setId(roomId);
        Room updatedRoom = roomRepository.save(room);

        return modelMapper.map(updatedRoom, RoomDto.class);
    }

    @Override
    public RoomDto updateRoomPartial(Long roomId, RoomDto roomDto) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        Room updatedRoom = roomRepository.save(room);

        return modelMapper.map(updatedRoom, RoomDto.class);
    }



    @Override
    public void deleteRoom(Long roomId) {

            Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        roomRepository.delete(room);
    }
}