package com.boldtech.logistics.dto;

public record DashboardSummary(
        long customers,
        long orders,
        long dispatches,
        long documents,
        long notifications
) {}
