package com.example._1lab.service.impl;

import com.example._1lab.dto.branch.BranchRequest;
import com.example._1lab.dto.branch.BranchResponse;
import com.example._1lab.entity.Branch;
import com.example._1lab.exception.ResourceNotFoundException;
import com.example._1lab.repository.BranchRepository;
import com.example._1lab.service.BranchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchServiceImpl implements BranchService {

    private static final Logger log = LoggerFactory.getLogger(BranchServiceImpl.class);

    private final BranchRepository branchRepository;

    public BranchServiceImpl(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    @Override
    public BranchResponse create(BranchRequest request) {
        Branch branch = new Branch();
        branch.setName(request.name());
        branch.setCity(request.city());
        Branch saved = branchRepository.save(branch);
        log.info("Created branch with id={}", saved.getId());
        return toResponse(saved);
    }

    @Override
    public List<BranchResponse> getAll() {
        return branchRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public BranchResponse getById(Long id) {
        return toResponse(findBranch(id));
    }

    @Override
    public BranchResponse update(Long id, BranchRequest request) {
        Branch branch = findBranch(id);
        branch.setName(request.name());
        branch.setCity(request.city());
        Branch updated = branchRepository.save(branch);
        log.info("Updated branch with id={}", id);
        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Branch branch = findBranch(id);
        branchRepository.delete(branch);
        log.info("Deleted branch with id={}", id);
    }

    private Branch findBranch(Long id) {
        return branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id=" + id));
    }

    private BranchResponse toResponse(Branch branch) {
        return new BranchResponse(branch.getId(), branch.getName(), branch.getCity());
    }
}
