package com.example._1lab.controller;

import com.example._1lab.dto.profile.CustomerProfileRequest;
import com.example._1lab.dto.profile.CustomerProfileResponse;
import com.example._1lab.service.CustomerProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class CustomerProfileController {

    private final CustomerProfileService profileService;

    public CustomerProfileController(CustomerProfileService profileService) {
        this.profileService = profileService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerProfileResponse create(@Valid @RequestBody CustomerProfileRequest request) {
        return profileService.create(request);
    }

    @GetMapping
    public List<CustomerProfileResponse> getAll() {
        return profileService.getAll();
    }

    @GetMapping("/{id}")
    public CustomerProfileResponse getById(@PathVariable Long id) {
        return profileService.getById(id);
    }

    @PutMapping("/{id}")
    public CustomerProfileResponse update(@PathVariable Long id, @Valid @RequestBody CustomerProfileRequest request) {
        return profileService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        profileService.delete(id);
    }
}
