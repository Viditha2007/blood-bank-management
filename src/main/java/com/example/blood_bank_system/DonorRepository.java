package com.example.blood_bank_system;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long> {
    // This interface now has methods like .save() and .findAll() automatically!
}