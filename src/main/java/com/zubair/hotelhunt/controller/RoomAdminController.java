package com.zubair.hotelhunt.controller;

import com.zubair.hotelhunt.dto.RoomDto;
import com.zubair.hotelhunt.entities.Room;
import com.zubair.hotelhunt.exception.ResourceNotFoundException;
import com.zubair.hotelhunt.service.InventoryService;
import com.zubair.hotelhunt.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/hotels/{hotelId}/rooms")

public class RoomAdminController {

    private final RoomService roomService;
    private final InventoryService inventoryService;

    // CREATE ROOM
    @PostMapping
    public ResponseEntity<RoomDto> createRoom(
            @PathVariable Long hotelId,
            @RequestBody RoomDto roomDto){

        RoomDto savedRoom = roomService.createNewRoom(hotelId, roomDto);

        return new ResponseEntity<>(savedRoom, HttpStatus.CREATED);
    }
    // GET ROOM BY ID
    @GetMapping("/{roomId}")
    public ResponseEntity<RoomDto> getRoomById(@PathVariable Long roomId){
        RoomDto roomDto = roomService.getRoomById(roomId);
        return ResponseEntity.ok(roomDto);
    }

    // GET ALL ROOMS
    @GetMapping
    public ResponseEntity<List<RoomDto>> getAllRooms(@PathVariable Long hotelId){
        List<RoomDto> rooms = roomService.getAllRoomsInHotel(hotelId);
        return ResponseEntity.ok(rooms);
    }

    // UPDATE ROOM
    @PutMapping("/{roomId}")
    public ResponseEntity<RoomDto> updateRoom(@PathVariable Long roomId,
                                              @RequestBody RoomDto roomDto){
        RoomDto updatedRoom = roomService.updateRoom(roomId, roomDto);
        return new ResponseEntity<>(updatedRoom, HttpStatus.ACCEPTED);
    }

    // PARTIAL UPDATE
    @PatchMapping("/{roomId}")
    public ResponseEntity<RoomDto> updateRoomPartial(@PathVariable Long roomId,
                                                     @RequestBody RoomDto roomDto){
        RoomDto updatedRoom = roomService.updateRoomPartial(roomId, roomDto);
        return ResponseEntity.ok(updatedRoom);
    }

    // DELETE ROOM
    @DeleteMapping("/{roomId}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long roomId){
        roomService.deleteRoom(roomId);
        return ResponseEntity.noContent().build();
    }

}