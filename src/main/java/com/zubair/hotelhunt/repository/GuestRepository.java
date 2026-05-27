package com.zubair.hotelhunt.repository;

import com.zubair.hotelhunt.entities.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}