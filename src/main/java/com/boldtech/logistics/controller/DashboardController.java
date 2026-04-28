package com.boldtech.logistics.controller;

import com.boldtech.logistics.dto.DashboardSummary;
import com.boldtech.logistics.repository.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final CustomerRepository customers;
    private final TransportOrderRepository orders;
    private final DispatchRepository dispatches;
    private final BusinessDocumentRepository documents;
    private final NotificationRepository notifications;

    public DashboardController(CustomerRepository customers,
                               TransportOrderRepository orders,
                               DispatchRepository dispatches,
                               BusinessDocumentRepository documents,
                               NotificationRepository notifications) {
        this.customers = customers;
        this.orders = orders;
        this.dispatches = dispatches;
        this.documents = documents;
        this.notifications = notifications;
    }

    @GetMapping("/summary")
    public DashboardSummary summary() {
        return new DashboardSummary(
                customers.count(),
                orders.count(),
                dispatches.count(),
                documents.count(),
                notifications.count()
        );
    }
}
