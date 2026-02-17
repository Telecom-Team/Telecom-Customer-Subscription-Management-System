package com.telecom.customer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.telecom.customer.dto.*;
import com.telecom.customer.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
@Validated
public class CustomerController {

  private final CustomerService service;

  public CustomerController(CustomerService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CreateCustomerRequest req) {
    return ResponseEntity.ok(service.create(req));
  }

  @GetMapping("/{id}")
  public ResponseEntity<CustomerResponse> get(@PathVariable Long id) {
    return ResponseEntity.ok(service.getById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<CustomerResponse> update(@PathVariable Long id, @Valid @RequestBody UpdateCustomerRequest req) {
    return ResponseEntity.ok(service.update(id, req));
  }

  @PutMapping("/{id}/plan")
  public ResponseEntity<CustomerResponse> assignPlan(@PathVariable Long id, @Valid @RequestBody AssignPlanRequest req) {
    return ResponseEntity.ok(service.assignPlan(id, req));
  }
}

