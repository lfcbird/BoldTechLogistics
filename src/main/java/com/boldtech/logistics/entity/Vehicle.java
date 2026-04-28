package com.boldtech.logistics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String plateNo;

    private String type;
    private String capacity;
    private boolean active = true;

    public Long getId() { return id; }
    public String getPlateNo() { return plateNo; }
    public String getType() { return type; }
    public String getCapacity() { return capacity; }
    public boolean isActive() { return active; }

    public void setId(Long id) { this.id = id; }
    public void setPlateNo(String plateNo) { this.plateNo = plateNo; }
    public void setType(String type) { this.type = type; }
    public void setCapacity(String capacity) { this.capacity = capacity; }
    public void setActive(boolean active) { this.active = active; }
}
