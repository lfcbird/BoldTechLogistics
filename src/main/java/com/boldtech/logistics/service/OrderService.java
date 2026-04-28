package com.boldtech.logistics.service;

import com.boldtech.logistics.dto.CreateOrderRequest;
import com.boldtech.logistics.entity.Customer;
import com.boldtech.logistics.entity.OrderStatus;
import com.boldtech.logistics.entity.TransportOrder;
import com.boldtech.logistics.repository.CustomerRepository;
import com.boldtech.logistics.repository.TransportOrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final TransportOrderRepository orders;
    private final CustomerRepository customers;

    public OrderService(TransportOrderRepository orders, CustomerRepository customers) {
        this.orders = orders;
        this.customers = customers;
    }

    public List<TransportOrder> findAll() {
        return orders.findAll();
    }

    public TransportOrder create(CreateOrderRequest request) {
        Customer customer = customers.findById(request.customerId())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        TransportOrder order = new TransportOrder();
        order.setCustomer(customer);
        order.setPickupAddress(request.pickupAddress());
        order.setDeliveryAddress(request.deliveryAddress());
        order.setStatus(OrderStatus.CREATED);
        return orders.save(order);
    }

    public TransportOrder updateStatus(Long id, OrderStatus status) {
        TransportOrder order = orders.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.setStatus(status);
        return orders.save(order);
    }
}
