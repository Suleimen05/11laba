package com.example._1lab.service;

import com.example._1lab.dto.rental.RentalRequest;
import com.example._1lab.dto.rental.RentalResponse;

import java.util.List;

public interface RentalService {
    RentalResponse create(RentalRequest request);
    List<RentalResponse> getAll();
    RentalResponse getById(Long id);
    RentalResponse update(Long id, RentalRequest request);
    void delete(Long id);
}
