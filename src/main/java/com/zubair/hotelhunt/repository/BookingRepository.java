package com.zubair.hotelhunt.repository;

import com.zubair.hotelhunt.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}