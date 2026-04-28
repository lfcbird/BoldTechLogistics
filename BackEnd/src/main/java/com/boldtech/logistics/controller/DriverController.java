package com.boldtech.logistics.controller;

import com.boldtech.logistics.entity.Driver;
import com.boldtech.logistics.repository.DriverRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {
    private final DriverRepository drivers;

    public DriverController(DriverRepository drivers) {
        this.drivers = drivers;
    }

    @GetMapping
    public List<Driver> findAll() {
        return drivers.findAll();
    }

    @PostMapping
    public Driver create(@Valid @RequestBody Driver driver) {
        return drivers.save(driver);
    }
}
