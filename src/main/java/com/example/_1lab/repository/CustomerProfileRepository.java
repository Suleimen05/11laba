package com.example._1lab.repository;

import com.example._1lab.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, Long> {
    boolean existsByCustomerId(Long customerId);
}
