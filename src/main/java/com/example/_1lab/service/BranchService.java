package com.example._1lab.service;

import com.example._1lab.dto.branch.BranchRequest;
import com.example._1lab.dto.branch.BranchResponse;

import java.util.List;

public interface BranchService {
    BranchResponse create(BranchRequest request);
    List<BranchResponse> getAll();
    BranchResponse getById(Long id);
    BranchResponse update(Long id, BranchRequest request);
    void delete(Long id);
}
