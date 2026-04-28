package com.boldtech.logistics.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
        @NotNull Long customerId,
        @NotBlank String pickupAddress,
        @NotBlank String deliveryAddress
) {}
