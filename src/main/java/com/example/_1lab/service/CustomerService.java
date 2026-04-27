package com.example._1lab.service;

import com.example._1lab.dto.customer.CustomerRequest;
import com.example._1lab.dto.customer.CustomerResponse;

import java.util.List;

public interface CustomerService {
    CustomerResponse create(CustomerRequest request);
    List<CustomerResponse> getAll();
    CustomerResponse getById(Long id);
    CustomerResponse update(Long id, CustomerRequest request);
    void delete(Long id);
}
