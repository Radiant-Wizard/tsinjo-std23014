package com.rw.tsinjo.repository;

import com.rw.tsinjo.model.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {
  List<Donation> findAllByPaymentStatus(String status);
}
