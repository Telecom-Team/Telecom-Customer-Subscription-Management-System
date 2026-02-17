package com.telecom.customer.dto;

public class CustomerResponse {
  private Long id;
  private String name;
  private String email;
  private String mobile;
  private String address;
  private Long activePlanId;

  public CustomerResponse(Long id, String name, String email, String mobile, String address, Long activePlanId) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.mobile = mobile;
    this.address = address;
    this.activePlanId = activePlanId;
  }

  public Long getId() { return id; }
  public String getName() { return name; }
  public String getEmail() { return email; }
  public String getMobile() { return mobile; }
  public String getAddress() { return address; }
  public Long getActivePlanId() { return activePlanId; }
}
