package com.boldtech.logistics.controller;

import com.boldtech.logistics.dto.CreateDispatchRequest;
import com.boldtech.logistics.entity.Dispatch;
import com.boldtech.logistics.entity.DispatchStatus;
import com.boldtech.logistics.service.DispatchService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dispatches")
public class DispatchController {
    private final DispatchService dispatches;

    public DispatchController(DispatchService dispatches) {
        this.dispatches = dispatches;
    }

    @GetMapping
    public List<Dispatch> findAll() {
        return dispatches.findAll();
    }

    @PostMapping
    public Dispatch create(@Valid @RequestBody CreateDispatchRequest request) {
        return dispatches.create(request);
    }

    @PatchMapping("/{id}/status")
    public Dispatch updateStatus(@PathVariable Long id, @RequestParam DispatchStatus status) {
        return dispatches.updateStatus(id, status);
    }
}
