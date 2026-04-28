package com.boldtech.logistics.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Dispatch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private TransportOrder order;

    @ManyToOne(optional = false)
    private Driver driver;

    @ManyToOne(optional = false)
    private Vehicle vehicle;

    @Enumerated(EnumType.STRING)
    private DispatchStatus status = DispatchStatus.SCHEDULED;

    private LocalDateTime scheduledAt = LocalDateTime.now();

    public Long getId() { return id; }
    public TransportOrder getOrder() { return order; }
    public Driver getDriver() { return driver; }
    public Vehicle getVehicle() { return vehicle; }
    public DispatchStatus getStatus() { return status; }
    public LocalDateTime getScheduledAt() { return scheduledAt; }

    public void setId(Long id) { this.id = id; }
    public void setOrder(TransportOrder order) { this.order = order; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
    public void setStatus(DispatchStatus status) { this.status = status; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }
}
