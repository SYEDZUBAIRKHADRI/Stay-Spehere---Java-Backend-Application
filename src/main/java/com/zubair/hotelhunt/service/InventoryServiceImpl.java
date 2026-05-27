package com.zubair.hotelhunt.service;

import com.zubair.hotelhunt.dto.HotelDto;
import com.zubair.hotelhunt.dto.HotelSearchRequest;
import com.zubair.hotelhunt.entities.Hotel;
import com.zubair.hotelhunt.entities.Inventory;
import com.zubair.hotelhunt.entities.Room;
import com.zubair.hotelhunt.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ModelMapper mapper;

    /**
     * Initialize inventory for a room for the next 365 days
     */
    @Override
    @Transactional
    public void initializeRoomForAYear(Room room) {

        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(365);

        List<Inventory> inventories = new ArrayList<>();

        for (LocalDate date = startDate; date.isBefore(endDate); date = date.plusDays(1)) {

            Inventory inventory = Inventory.builder()
                    .hotel(room.getHotel())
                    .room(room)
                    .city(room.getHotel().getCity())
                    .date(date)
                    .bookedCount(0)
                    .reservedCount(0)
                    .totalCount(room.getTotalCount())
                    .surgeFactor(BigDecimal.ONE)
                    .price(room.getBasePrice())
                    .closed(false)
                    .build();

            inventories.add(inventory);
        }

        inventoryRepository.saveAll(inventories);

        log.info("Initialized {} inventory rows for room {}", inventories.size(), room.getId());
    }

    /**
     * Delete all future inventories when room config changes
     */
    @Transactional
    @Override
    public void deleteAllFutureInventories(Room room) {

        LocalDate today = LocalDate.now();

        inventoryRepository.deleteByRoomAndDateGreaterThanEqual(room, today);

        log.info("Deleted future inventories for room {}", room.getId());
    }

    /**
     * Search hotels with available inventory
     */
    @Override
    public Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest) {

        Pageable pageable = PageRequest.of(
                hotelSearchRequest.getPage(),
                hotelSearchRequest.getPage_size()
        );

        long dateCount = ChronoUnit.DAYS.between(
                hotelSearchRequest.getStartDay(),
                hotelSearchRequest.getEndDay()
        ) + 1;

        Page<Hotel> hotelPage =
                inventoryRepository.findHotelsWithAvailableInventory(
                        hotelSearchRequest.getCity(),
                        hotelSearchRequest.getStartDay(),
                        hotelSearchRequest.getEndDay(),
                        hotelSearchRequest.getRoomsCount(),
                        dateCount,
                        pageable
                );

        return hotelPage.map(hotel -> mapper.map(hotel, HotelDto.class));
    }
}