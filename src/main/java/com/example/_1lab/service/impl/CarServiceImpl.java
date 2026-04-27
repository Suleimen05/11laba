package com.example._1lab.service.impl;

import com.example._1lab.dto.car.CarRequest;
import com.example._1lab.dto.car.CarResponse;
import com.example._1lab.entity.Branch;
import com.example._1lab.entity.Car;
import com.example._1lab.exception.ResourceNotFoundException;
import com.example._1lab.repository.BranchRepository;
import com.example._1lab.repository.CarRepository;
import com.example._1lab.service.CarService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private static final Logger log = LoggerFactory.getLogger(CarServiceImpl.class);

    private final CarRepository carRepository;
    private final BranchRepository branchRepository;

    public CarServiceImpl(CarRepository carRepository, BranchRepository branchRepository) {
        this.carRepository = carRepository;
        this.branchRepository = branchRepository;
    }

    @Override
    public CarResponse create(CarRequest request) {
        Branch branch = findBranch(request.branchId());
        Car car = new Car();
        map(car, request, branch);
        Car saved = carRepository.save(car);
        log.info("Created car with id={}", saved.getId());
        return toResponse(saved);
    }

    @Override
    public List<CarResponse> getAll() {
        return carRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public CarResponse getById(Long id) {
        return toResponse(findCar(id));
    }

    @Override
    public CarResponse update(Long id, CarRequest request) {
        Car car = findCar(id);
        Branch branch = findBranch(request.branchId());
        map(car, request, branch);
        Car updated = carRepository.save(car);
        log.info("Updated car with id={}", id);
        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Car car = findCar(id);
        carRepository.delete(car);
        log.info("Deleted car with id={}", id);
    }

    private Branch findBranch(Long id) {
        return branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id=" + id));
    }

    private Car findCar(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id=" + id));
    }

    private void map(Car car, CarRequest request, Branch branch) {
        car.setBrand(request.brand());
        car.setModel(request.model());
        car.setPlateNumber(request.plateNumber());
        car.setDailyPrice(request.dailyPrice());
        car.setAvailable(request.available());
        car.setBranch(branch);
    }

    private CarResponse toResponse(Car car) {
        return new CarResponse(
                car.getId(),
                car.getBrand(),
                car.getModel(),
                car.getPlateNumber(),
                car.getDailyPrice(),
                car.isAvailable(),
                car.getBranch().getId(),
                car.getBranch().getName()
        );
    }
}
