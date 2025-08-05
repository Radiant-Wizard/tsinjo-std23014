package com.rw.tsinjo.repository;

import com.rw.tsinjo.model.Donation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {
  List<Donation> findAllByPaymentStatus(String status);
}
