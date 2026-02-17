package com.telecom.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerCreateRequest {

  @NotBlank
  private String name;

  @Email @NotBlank
  private String email;

  @NotBlank
  @Pattern(regexp = "^[0-9]{10}$", message = "Mobile must be 10 digits")
  private String mobile;

  @NotBlank
  private String address;

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getMobile() { return mobile; }
  public void setMobile(String mobile) { this.mobile = mobile; }
  public String getAddress() { return address; }
  public void setAddress(String address) { this.address = address; }
}
