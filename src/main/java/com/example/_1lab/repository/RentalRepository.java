package com.example._1lab.repository;

import com.example._1lab.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    boolean existsByCarIdAndIdNot(Long carId, Long id);
}
