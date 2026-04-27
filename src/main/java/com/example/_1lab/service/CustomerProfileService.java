package com.example._1lab.service;

import com.example._1lab.dto.profile.CustomerProfileRequest;
import com.example._1lab.dto.profile.CustomerProfileResponse;

import java.util.List;

public interface CustomerProfileService {
    CustomerProfileResponse create(CustomerProfileRequest request);
    List<CustomerProfileResponse> getAll();
    CustomerProfileResponse getById(Long id);
    CustomerProfileResponse update(Long id, CustomerProfileRequest request);
    void delete(Long id);
}
