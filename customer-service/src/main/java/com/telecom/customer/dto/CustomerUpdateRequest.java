package com.telecom.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerUpdateRequest {

  @NotBlank
  private String name;

  @NotBlank
  @Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits")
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
