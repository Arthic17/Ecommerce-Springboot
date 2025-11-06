package com.hex.ecom.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductReqDto(
        @NotNull(message = "Title cannot be null")
        @NotBlank(message = "Title cannot be blank")
        @Size(max = 255, message = "Title must be less than 255 characters")
        String title,

        @NotNull(message = "Description cannot be null")
        @NotBlank(message = "Description cannot be blank")
        @Size(max = 1000, message = "Description must be less than 1000 characters")
        String description,

        @NotNull(message = "Category cannot be null")
        @NotBlank(message = "Category cannot be blank")
        String category,

        @NotNull(message = "Price cannot be null")
        Double price
) {}
