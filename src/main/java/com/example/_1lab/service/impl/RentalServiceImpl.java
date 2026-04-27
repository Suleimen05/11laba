package com.example._1lab.service.impl;

import com.example._1lab.dto.rental.RentalRequest;
import com.example._1lab.dto.rental.RentalResponse;
import com.example._1lab.entity.Car;
import com.example._1lab.entity.Customer;
import com.example._1lab.entity.Rental;
import com.example._1lab.exception.BusinessException;
import com.example._1lab.exception.ResourceNotFoundException;
import com.example._1lab.repository.CarRepository;
import com.example._1lab.repository.CustomerRepository;
import com.example._1lab.repository.RentalRepository;
import com.example._1lab.service.RentalService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class RentalServiceImpl implements RentalService {

    private static final Logger log = LoggerFactory.getLogger(RentalServiceImpl.class);

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;
    private final CarRepository carRepository;

    public RentalServiceImpl(RentalRepository rentalRepository, CustomerRepository customerRepository, CarRepository carRepository) {
        this.rentalRepository = rentalRepository;
        this.customerRepository = customerRepository;
        this.carRepository = carRepository;
    }

    @Override
    public RentalResponse create(RentalRequest request) {
        Customer customer = findCustomer(request.customerId());
        Car car = findCar(request.carId());
        validateDates(request);
        validateCarAvailabilityForRental(car, null);

        Rental rental = new Rental();
        map(rental, request, customer, car);
        Rental saved = rentalRepository.save(rental);
        car.setAvailable(false);
        carRepository.save(car);
        log.info("Created rental with id={}", saved.getId());
        return toResponse(saved);
    }

    @Override
    public List<RentalResponse> getAll() {
        return rentalRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public RentalResponse getById(Long id) {
        return toResponse(findRental(id));
    }

    @Override
    public RentalResponse update(Long id, RentalRequest request) {
        Rental rental = findRental(id);
        Customer customer = findCustomer(request.customerId());
        Car car = findCar(request.carId());
        validateDates(request);
        validateCarAvailabilityForRental(car, id);

        map(rental, request, customer, car);
        Rental updated = rentalRepository.save(rental);
        car.setAvailable(false);
        carRepository.save(car);
        log.info("Updated rental with id={}", id);
        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Rental rental = findRental(id);
        Car car = rental.getCar();
        rentalRepository.delete(rental);
        car.setAvailable(true);
        carRepository.save(car);
        log.info("Deleted rental with id={}", id);
    }

    private void validateDates(RentalRequest request) {
        if (request.endDate().isBefore(request.startDate())) {
            throw new BusinessException("End date cannot be before start date");
        }
    }

    private void validateCarAvailabilityForRental(Car car, Long rentalId) {
        boolean usedByAnotherRental = rentalId == null
                ? !car.isAvailable()
                : rentalRepository.existsByCarIdAndIdNot(car.getId(), rentalId) && !car.isAvailable();
        if (usedByAnotherRental) {
            throw new BusinessException("Car is not available for rental");
        }
    }

    private void map(Rental rental, RentalRequest request, Customer customer, Car car) {
        rental.setStartDate(request.startDate());
        rental.setEndDate(request.endDate());
        rental.setStatus(request.status());
        rental.setCustomer(customer);
        rental.setCar(car);
        rental.setTotalPrice(calculateTotalPrice(car, request));
    }

    private BigDecimal calculateTotalPrice(Car car, RentalRequest request) {
        long days = Math.max(1, ChronoUnit.DAYS.between(request.startDate(), request.endDate()) + 1);
        return car.getDailyPrice().multiply(BigDecimal.valueOf(days));
    }

    private Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id=" + id));
    }

    private Car findCar(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id=" + id));
    }

    private Rental findRental(Long id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rental not found with id=" + id));
    }

    private RentalResponse toResponse(Rental rental) {
        return new RentalResponse(
                rental.getId(),
                rental.getStartDate(),
                rental.getEndDate(),
                rental.getStatus(),
                rental.getTotalPrice(),
                rental.getCustomer().getId(),
                rental.getCustomer().getEmail(),
                rental.getCar().getId(),
                rental.getCar().getPlateNumber()
        );
    }
}
