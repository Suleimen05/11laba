package com.example._1lab.service;

import com.example._1lab.dto.customer.CustomerRequest;
import com.example._1lab.dto.customer.CustomerResponse;
import com.example._1lab.entity.Customer;
import com.example._1lab.exception.ResourceNotFoundException;
import com.example._1lab.repository.CustomerRepository;
import com.example._1lab.service.impl.CustomerServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Test
    void createShouldReturnSavedCustomer() {
        CustomerRequest request = new CustomerRequest("Ivan", "Petrov", "ivan@mail.com");
        Customer saved = new Customer();
        saved.setId(1L);
        saved.setFirstName("Ivan");
        saved.setLastName("Petrov");
        saved.setEmail("ivan@mail.com");

        when(customerRepository.save(any(Customer.class))).thenReturn(saved);

        CustomerResponse response = customerService.create(request);

        assertEquals(1L, response.id());
        assertEquals("Ivan", response.firstName());
        assertEquals("ivan@mail.com", response.email());
        verify(customerRepository).save(any(Customer.class));
    }

    @Test
    void getByIdShouldThrowWhenCustomerMissing() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> customerService.getById(99L));
    }
}
