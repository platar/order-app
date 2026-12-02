package com.example.orderapp.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record OrderRequest(
        @NotBlank(message = "orderNumber is required")
        @Size(min = 6, message = "orderNumber must be at least 6 characters")
        String orderNumber,

        @NotBlank(message = "customerName is required")
        String customerName,

        @NotNull(message = "totalAmount is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "totalAmount must be greater than zero")
        @Digits(integer = 17, fraction = 2, message = "totalAmount has an invalid format")
        BigDecimal totalAmount,

        @NotBlank(message = "status is required")
        String status
) {
}
