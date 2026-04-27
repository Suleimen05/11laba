package com.example._1lab.service.impl;

import com.example._1lab.dto.customer.CustomerRequest;
import com.example._1lab.dto.customer.CustomerResponse;
import com.example._1lab.entity.Customer;
import com.example._1lab.exception.ResourceNotFoundException;
import com.example._1lab.repository.CustomerRepository;
import com.example._1lab.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private static final Logger log = LoggerFactory.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponse create(CustomerRequest request) {
        Customer customer = new Customer();
        map(customer, request);
        Customer saved = customerRepository.save(customer);
        log.info("Created customer with id={}", saved.getId());
        return toResponse(saved);
    }

    @Override
    public List<CustomerResponse> getAll() {
        return customerRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public CustomerResponse getById(Long id) {
        return toResponse(findCustomer(id));
    }

    @Override
    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = findCustomer(id);
        map(customer, request);
        Customer updated = customerRepository.save(customer);
        log.info("Updated customer with id={}", id);
        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Customer customer = findCustomer(id);
        customerRepository.delete(customer);
        log.info("Deleted customer with id={}", id);
    }

    private Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id=" + id));
    }

    private void map(Customer customer, CustomerRequest request) {
        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setEmail(request.email());
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail()
        );
    }
}
