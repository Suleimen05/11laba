package com.example._1lab.dto.branch;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BranchRequest(
        @NotBlank(message = "Branch name is required")
        @Size(max = 100, message = "Branch name must be at most 100 characters")
        String name,

        @NotBlank(message = "City is required")
        @Size(max = 150, message = "City must be at most 150 characters")
        String city
) {
}
