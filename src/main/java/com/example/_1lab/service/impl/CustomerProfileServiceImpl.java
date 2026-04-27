package com.example._1lab.service.impl;

import com.example._1lab.dto.profile.CustomerProfileRequest;
import com.example._1lab.dto.profile.CustomerProfileResponse;
import com.example._1lab.entity.Customer;
import com.example._1lab.entity.CustomerProfile;
import com.example._1lab.exception.BusinessException;
import com.example._1lab.exception.ResourceNotFoundException;
import com.example._1lab.repository.CustomerProfileRepository;
import com.example._1lab.repository.CustomerRepository;
import com.example._1lab.service.CustomerProfileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerProfileServiceImpl implements CustomerProfileService {

    private static final Logger log = LoggerFactory.getLogger(CustomerProfileServiceImpl.class);

    private final CustomerProfileRepository profileRepository;
    private final CustomerRepository customerRepository;

    public CustomerProfileServiceImpl(CustomerProfileRepository profileRepository, CustomerRepository customerRepository) {
        this.profileRepository = profileRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerProfileResponse create(CustomerProfileRequest request) {
        if (profileRepository.existsByCustomerId(request.customerId())) {
            throw new BusinessException("Customer already has a profile");
        }
        Customer customer = findCustomer(request.customerId());
        CustomerProfile profile = new CustomerProfile();
        map(profile, request, customer);
        CustomerProfile saved = profileRepository.save(profile);
        customer.setProfile(saved);
        log.info("Created customer profile with id={}", saved.getId());
        return toResponse(saved);
    }

    @Override
    public List<CustomerProfileResponse> getAll() {
        return profileRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public CustomerProfileResponse getById(Long id) {
        return toResponse(findProfile(id));
    }

    @Override
    public CustomerProfileResponse update(Long id, CustomerProfileRequest request) {
        CustomerProfile profile = findProfile(id);
        Customer customer = findCustomer(request.customerId());
        if (!profile.getCustomer().getId().equals(request.customerId()) && profileRepository.existsByCustomerId(request.customerId())) {
            throw new BusinessException("Customer already has a profile");
        }
        map(profile, request, customer);
        CustomerProfile updated = profileRepository.save(profile);
        log.info("Updated customer profile with id={}", id);
        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        CustomerProfile profile = findProfile(id);
        profileRepository.delete(profile);
        log.info("Deleted customer profile with id={}", id);
    }

    private Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id=" + id));
    }

    private CustomerProfile findProfile(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer profile not found with id=" + id));
    }

    private void map(CustomerProfile profile, CustomerProfileRequest request, Customer customer) {
        profile.setDriverLicenseNumber(request.driverLicenseNumber());
        profile.setPhoneNumber(request.phoneNumber());
        profile.setAddress(request.address());
        profile.setCustomer(customer);
    }

    private CustomerProfileResponse toResponse(CustomerProfile profile) {
        return new CustomerProfileResponse(
                profile.getId(),
                profile.getDriverLicenseNumber(),
                profile.getPhoneNumber(),
                profile.getAddress(),
                profile.getCustomer().getId()
        );
    }
}
