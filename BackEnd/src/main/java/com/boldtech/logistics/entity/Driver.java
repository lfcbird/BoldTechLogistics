package com.boldtech.logistics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    private String licenseNo;
    private String phone;
    private boolean active = true;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLicenseNo() { return licenseNo; }
    public String getPhone() { return phone; }
    public boolean isActive() { return active; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setLicenseNo(String licenseNo) { this.licenseNo = licenseNo; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setActive(boolean active) { this.active = active; }
}
