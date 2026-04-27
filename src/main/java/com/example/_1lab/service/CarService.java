package com.example._1lab.service;

import com.example._1lab.dto.car.CarRequest;
import com.example._1lab.dto.car.CarResponse;

import java.util.List;

public interface CarService {
    CarResponse create(CarRequest request);
    List<CarResponse> getAll();
    CarResponse getById(Long id);
    CarResponse update(Long id, CarRequest request);
    void delete(Long id);
}
