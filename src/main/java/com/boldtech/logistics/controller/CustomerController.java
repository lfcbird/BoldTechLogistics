package com.boldtech.logistics.controller;

import com.boldtech.logistics.entity.Customer;
import com.boldtech.logistics.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerRepository customers;

    public CustomerController(CustomerRepository customers) {
        this.customers = customers;
    }

    @GetMapping
    public List<Customer> findAll() {
        return customers.findAll();
    }

    @PostMapping
    public Customer create(@Valid @RequestBody Customer customer) {
        return customers.save(customer);
    }

    @GetMapping("/{id}")
    public Customer findById(@PathVariable Long id) {
        return customers.findById(id).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }
}
