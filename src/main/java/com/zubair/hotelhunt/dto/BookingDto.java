package com.zubair.hotelhunt.dto;

import com.zubair.hotelhunt.entities.*;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingDto {

    private Long id;

//    private Hotel hotel;
//    private Room room;
//    private User user;
    private Integer roomCount;
    private LocalDate checkinDate;
    private LocalDate checkoutDate;
    private BookingStatus bookingStatus;
    private Set<Guest> guests;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
