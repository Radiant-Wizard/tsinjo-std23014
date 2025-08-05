package com.rw.tsinjo.repository;

import com.rw.tsinjo.model.Payment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
  List<Payment> findAllByStatus(String status);
}
