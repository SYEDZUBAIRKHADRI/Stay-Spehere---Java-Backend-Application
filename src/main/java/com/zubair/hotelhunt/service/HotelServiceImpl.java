package com.zubair.hotelhunt.service;

import com.zubair.hotelhunt.dto.HotelDto;
import com.zubair.hotelhunt.dto.HotelInfoDto;
import com.zubair.hotelhunt.dto.RoomDto;
import com.zubair.hotelhunt.entities.Hotel;
import com.zubair.hotelhunt.entities.Room;
import com.zubair.hotelhunt.exception.ResourceNotFoundException;
import com.zubair.hotelhunt.repository.HotelRepository;
import com.zubair.hotelhunt.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService{

    private final InventoryService inventoryService;
    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;
    private final ModelMapper mapper;

    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("Creating a new Hotel {}",hotelDto.getName());
        Hotel hotel = mapper.map(hotelDto, Hotel.class);
        hotel.setActive(false); // at starting no hotel is created
        Hotel toSaved = hotelRepository.save(hotel);
        log.info("Created a new Hotel with ID{}",hotelDto.getId());
        return mapper.map(toSaved,HotelDto.class);

    }

    @Override
    public HotelDto getHotelById(Long id) {
        log.info("Finding a  Hotel id {}",id);
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Hotel with id "+id +"not found"));
        return mapper.map(hotel, HotelDto.class);
    }

    @Override
    public void deleteHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("No id found with hotel "+id));

        hotelRepository.deleteById(hotel.getId());
        for(Room room: hotel.getRooms()){
            inventoryService.deleteAllFutureInventories(room);
            roomRepository.deleteById(room.getId());
        }
        hotelRepository.deleteById(id);

    }


    @Override
    public HotelDto updateHotel(Long id, HotelDto updateHotel) {

        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("No hotel found "+id));

        mapper.map(updateHotel, Hotel.class);
        hotel.setId(id); // very important to set id
        Hotel toSaved = hotelRepository.save(hotel);

        return mapper.map(toSaved,HotelDto.class);
    }

    @Override
    public HotelDto updateHotelPartial(Long id, HotelDto hotelDto) {

        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No hotel found " + id));

        mapper.map(hotelDto, hotel);

        Hotel savingUpdated = hotelRepository.save(hotel);

        return mapper.map(savingUpdated, HotelDto.class);
    }

    @Override
    @Transactional
    public void activateHotel(Long hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("No hotel found with " + hotelId));

        hotel.setActive(true);

        hotelRepository.save(hotel);   // IMPORTANT

        // CREATE Inventory for all Rooms
        for (Room room : hotel.getRooms()) {
            inventoryService.initializeRoomForAYear(room);
        }
    }

    @Override
    public HotelInfoDto getHotelInfoById(Long hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("No hotel found with id: " + hotelId));

        List<RoomDto> rooms = hotel.getRooms()
                .stream()
                .map(room -> mapper.map(room, RoomDto.class))
                .toList();

        HotelDto hotelDto = mapper.map(hotel, HotelDto.class);

        return new HotelInfoDto(hotelDto, rooms);
    }

    @Override
    public List<HotelDto> getAllHotels() {

        List<Hotel> hotels = hotelRepository.findAll(Sort.by("id"));

        return hotels.stream()
                .map(hotel -> mapper.map(hotel, HotelDto.class))
                .toList();
    }


}
