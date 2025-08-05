package com.rw.tsinjo.repository;

import com.rw.tsinjo.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
  List<Payment> findAllByStatus(String status);
}
