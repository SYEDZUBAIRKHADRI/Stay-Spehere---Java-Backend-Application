package com.zubair.hotelhunt.repository;

import com.zubair.hotelhunt.entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}