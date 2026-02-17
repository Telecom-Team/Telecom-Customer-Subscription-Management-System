package com.telecom.customer.service;

import org.springframework.stereotype.Service;

import com.telecom.customer.dto.*;
import com.telecom.customer.entity.Customer;
import com.telecom.customer.exception.BadRequestException;
import com.telecom.customer.exception.ResourceNotFoundException;
import com.telecom.customer.repository.CustomerRepository;

@Service
public class CustomerService {

  private final CustomerRepository repo;

  public CustomerService(CustomerRepository repo) {
    this.repo = repo;
  }

  public CustomerResponse create(CreateCustomerRequest req) {
    if (repo.existsByEmail(req.getEmail())) {
      throw new BadRequestException("Email already exists");
    }
    Customer c = new Customer(req.getName(), req.getEmail(), req.getMobile(), req.getAddress());
    Customer saved = repo.save(c);
    return toResponse(saved);
  }

  public CustomerResponse getById(Long id) {
    Customer c = repo.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
    return toResponse(c);
  }

  public CustomerResponse update(Long id, UpdateCustomerRequest req) {
    Customer c = repo.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
    c.setName(req.getName());
    c.setMobile(req.getMobile());
    c.setAddress(req.getAddress());
    return toResponse(repo.save(c));
  }

  public CustomerResponse assignPlan(Long id, AssignPlanRequest req) {
    Customer c = repo.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
    c.setActivePlanId(req.getPlanId());
    return toResponse(repo.save(c));
  }

  private CustomerResponse toResponse(Customer c) {
    return new CustomerResponse(
        c.getId(), c.getName(), c.getEmail(), c.getMobile(), c.getAddress(), c.getActivePlanId()
    );
  }
}
