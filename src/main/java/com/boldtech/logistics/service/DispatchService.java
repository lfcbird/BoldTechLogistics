package com.boldtech.logistics.service;

import com.boldtech.logistics.dto.CreateDispatchRequest;
import com.boldtech.logistics.entity.*;
import com.boldtech.logistics.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DispatchService {
    private final DispatchRepository dispatches;
    private final TransportOrderRepository orders;
    private final DriverRepository drivers;
    private final VehicleRepository vehicles;

    public DispatchService(DispatchRepository dispatches,
                           TransportOrderRepository orders,
                           DriverRepository drivers,
                           VehicleRepository vehicles) {
        this.dispatches = dispatches;
        this.orders = orders;
        this.drivers = drivers;
        this.vehicles = vehicles;
    }

    public List<Dispatch> findAll() {
        return dispatches.findAll();
    }

    public Dispatch create(CreateDispatchRequest request) {
        TransportOrder order = orders.findById(request.orderId())
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        Driver driver = drivers.findById(request.driverId())
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));
        Vehicle vehicle = vehicles.findById(request.vehicleId())
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

        Dispatch dispatch = new Dispatch();
        dispatch.setOrder(order);
        dispatch.setDriver(driver);
        dispatch.setVehicle(vehicle);
        dispatch.setStatus(DispatchStatus.SCHEDULED);

        order.setStatus(OrderStatus.ASSIGNED);
        orders.save(order);

        return dispatches.save(dispatch);
    }

    public Dispatch updateStatus(Long id, DispatchStatus status) {
        Dispatch dispatch = dispatches.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Dispatch not found"));
        dispatch.setStatus(status);

        if (status == DispatchStatus.IN_PROGRESS) {
            dispatch.getOrder().setStatus(OrderStatus.IN_TRANSIT);
            orders.save(dispatch.getOrder());
        }
        if (status == DispatchStatus.DELIVERED) {
            dispatch.getOrder().setStatus(OrderStatus.DELIVERED);
            orders.save(dispatch.getOrder());
        }

        return dispatches.save(dispatch);
    }
}
