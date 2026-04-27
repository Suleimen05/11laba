package com.example._1lab.service;

import com.example._1lab.dto.rental.RentalRequest;
import com.example._1lab.dto.rental.RentalResponse;
import com.example._1lab.entity.Branch;
import com.example._1lab.entity.Car;
import com.example._1lab.entity.Customer;
import com.example._1lab.entity.Rental;
import com.example._1lab.entity.RentalStatus;
import com.example._1lab.exception.BusinessException;
import com.example._1lab.repository.CarRepository;
import com.example._1lab.repository.CustomerRepository;
import com.example._1lab.repository.RentalRepository;
import com.example._1lab.service.impl.RentalServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RentalServiceImplTest {

    @Mock
    private RentalRepository rentalRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private RentalServiceImpl rentalService;

    @Test
    void createShouldCalculateTotalPriceAndMakeCarUnavailable() {
        Customer customer = new Customer();
        customer.setId(1L);
        customer.setEmail("user@mail.com");

        Branch branch = new Branch();
        branch.setId(5L);
        branch.setName("Central");

        Car car = new Car();
        car.setId(2L);
        car.setPlateNumber("123ABC");
        car.setAvailable(true);
        car.setDailyPrice(BigDecimal.valueOf(25));
        car.setBranch(branch);

        Rental saved = new Rental();
        saved.setId(10L);
        saved.setCustomer(customer);
        saved.setCar(car);
        saved.setStartDate(LocalDate.of(2026, 4, 1));
        saved.setEndDate(LocalDate.of(2026, 4, 3));
        saved.setStatus(RentalStatus.CREATED);
        saved.setTotalPrice(BigDecimal.valueOf(75));

        RentalRequest request = new RentalRequest(
                LocalDate.of(2026, 4, 1),
                LocalDate.of(2026, 4, 3),
                RentalStatus.CREATED,
                1L,
                2L
        );

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(carRepository.findById(2L)).thenReturn(Optional.of(car));
        when(rentalRepository.save(any(Rental.class))).thenReturn(saved);

        RentalResponse response = rentalService.create(request);

        assertEquals(BigDecimal.valueOf(75), response.totalPrice());
        verify(carRepository, times(1)).save(car);
    }

    @Test
    void createShouldThrowWhenCarUnavailable() {
        Customer customer = new Customer();
        customer.setId(1L);

        Branch branch = new Branch();
        branch.setId(5L);
        branch.setName("Central");

        Car car = new Car();
        car.setId(2L);
        car.setAvailable(false);
        car.setDailyPrice(BigDecimal.valueOf(25));
        car.setBranch(branch);

        RentalRequest request = new RentalRequest(
                LocalDate.of(2026, 4, 1),
                LocalDate.of(2026, 4, 3),
                RentalStatus.CREATED,
                1L,
                2L
        );

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(carRepository.findById(2L)).thenReturn(Optional.of(car));

        assertThrows(BusinessException.class, () -> rentalService.create(request));
    }
}
