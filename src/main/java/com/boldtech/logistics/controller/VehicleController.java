package com.boldtech.logistics.controller;

import com.boldtech.logistics.entity.Vehicle;
import com.boldtech.logistics.repository.VehicleRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleRepository vehicles;

    public VehicleController(VehicleRepository vehicles) {
        this.vehicles = vehicles;
    }

    @GetMapping
    public List<Vehicle> findAll() {
        return vehicles.findAll();
    }

    @PostMapping
    public Vehicle create(@Valid @RequestBody Vehicle vehicle) {
        return vehicles.save(vehicle);
    }
}
