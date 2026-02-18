package com.telecom.customer.dto;

import jakarta.validation.constraints.NotBlank;

public class CustomerUpdateRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String mobile;

    @NotBlank
    private String address;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
