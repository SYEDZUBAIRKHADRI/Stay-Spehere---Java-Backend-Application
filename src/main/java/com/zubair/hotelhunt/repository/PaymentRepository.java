package com.zubair.hotelhunt.repository;

import com.zubair.hotelhunt.entities.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}