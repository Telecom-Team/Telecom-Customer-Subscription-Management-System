package com.telecom.customer.dto;

import com.telecom.customer.entity.UserRole;

public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
    private String mobile;
    private String address;
    private UserRole role;
    private Long activePlanId;

    public CustomerResponse(Long id, String name, String email, String mobile, String address, UserRole role, Long activePlanId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.address = address;
        this.role = role;
        this.activePlanId = activePlanId;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
    public String getAddress() { return address; }
    public UserRole getRole() { return role; }
    public Long getActivePlanId() { return activePlanId; }
}
