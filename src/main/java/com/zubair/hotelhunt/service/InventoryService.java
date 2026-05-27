package com.zubair.hotelhunt.service;

import com.zubair.hotelhunt.dto.HotelDto;
import com.zubair.hotelhunt.dto.HotelSearchRequest;
import com.zubair.hotelhunt.entities.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    public void deleteAllFutureInventories(Room room);

    Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
