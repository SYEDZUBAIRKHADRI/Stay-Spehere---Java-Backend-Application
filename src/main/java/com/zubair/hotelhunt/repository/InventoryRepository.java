package com.zubair.hotelhunt.repository;

import com.zubair.hotelhunt.dto.HotelDto;
import com.zubair.hotelhunt.dto.HotelSearchRequest;
import com.zubair.hotelhunt.entities.Hotel;
import com.zubair.hotelhunt.entities.Inventory;
import com.zubair.hotelhunt.entities.Room;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    void deleteByRoomAndDateGreaterThanEqual(Room room, LocalDate date);

       @Query("""
        SELECT DISTINCT i.hotel
        FROM Inventory i
        WHERE i.city = :city
            AND i.date BETWEEN :startDay AND :endDay
            AND i.closed = false
            AND (i.totalCount - i.bookedCount - i.reservedCount) >= :roomsCount
        GROUP BY i.hotel, i.room
        HAVING COUNT(i.date) = :dateCount
    """)
    Page<Hotel> findHotelsWithAvailableInventory(
            @Param("city") String city,
            @Param("startDay") LocalDate startDay,
            @Param("endDay") LocalDate endDay,
            @Param("roomsCount") Integer roomsCount,
            @Param("dateCount") Long dateCount,
            Pageable pageable
    );

    @Query("""
SELECT i
FROM Inventory i
WHERE i.room.id = :roomId
    AND i.date BETWEEN :startDate AND :endDate
    AND i.closed = false
    AND (i.totalCount - i.bookedCount - i.reservedCount) >= :roomsCount
""")
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<Inventory> findAndLockAvailableInventory(
            @Param("roomId") Long roomId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("roomsCount") Integer roomsCount
    );
}