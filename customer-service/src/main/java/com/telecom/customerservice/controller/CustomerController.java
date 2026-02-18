package com.telecom.customerservice.controller;

import com.telecom.customerservice.dto.AggregatedProfileResponse;
import com.telecom.customerservice.dto.CustomerRequest;
import com.telecom.customerservice.dto.CustomerResponse;
import com.telecom.customerservice.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

  private final CustomerService customerService;

  public CustomerController(CustomerService customerService) {
    this.customerService = customerService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public CustomerResponse createCustomer(@RequestBody @Valid CustomerRequest request) {
    return customerService.create(request);
  }

  @GetMapping("/{id}")
  public CustomerResponse getProfile(@PathVariable Long id) {
    return customerService.getById(id);
  }

  @PutMapping("/{id}")
  public CustomerResponse updateCustomer(@PathVariable Long id, @RequestBody @Valid CustomerRequest request) {
    return customerService.update(id, request);
  }

  @GetMapping("/{id}/aggregate")
  public AggregatedProfileResponse aggregateProfile(@PathVariable Long id, @RequestParam Long planId) {
    return customerService.aggregate(id, planId);
  }
}
