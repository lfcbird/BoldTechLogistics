package com.boldtech.logistics.dto;

import jakarta.validation.constraints.NotNull;

public record CreateDispatchRequest(
        @NotNull Long orderId,
        @NotNull Long driverId,
        @NotNull Long vehicleId
) {}
