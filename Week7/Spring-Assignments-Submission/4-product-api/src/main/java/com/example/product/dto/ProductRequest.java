package com.example.product.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequest(
        @NotBlank @Size(min = 3, max = 50) String name,
        String description,
        @NotNull @Positive @DecimalMax("100000") Double price,
        @NotNull @Min(0) @Max(1000) Integer quantity,
        @NotNull @Pattern(regexp = "ELECTRONICS|BOOKS|CLOTHING|GROCERY") String category) {

    // Runs before validation, so outer spaces never count toward the length
    public ProductRequest {
        name = name == null ? null : name.strip();
    }
}
