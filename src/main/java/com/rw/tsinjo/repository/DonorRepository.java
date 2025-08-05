package com.rw.tsinjo.repository;

import com.rw.tsinjo.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonorRepository extends JpaRepository<Donor, String> {
}
