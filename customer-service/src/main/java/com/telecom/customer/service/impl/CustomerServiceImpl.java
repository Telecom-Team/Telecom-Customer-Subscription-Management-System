package com.telecom.customer.service.impl;

import com.telecom.customer.dto.AssignPlanRequest;
import com.telecom.customer.dto.CustomerInitRequest;
import com.telecom.customer.dto.CustomerResponse;
import com.telecom.customer.dto.CustomerUpdateRequest;
import com.telecom.customer.entity.Customer;
import com.telecom.customer.exception.ResourceNotFoundException;
import com.telecom.customer.repository.CustomerRepository;
import com.telecom.customer.service.CustomerService;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repo;

    public CustomerServiceImpl(CustomerRepository repo) {
        this.repo = repo;
    }
    @Override
    public CustomerResponse init(CustomerInitRequest req) {
        // if already exists, return existing (idempotent)
        Customer c = repo.findById(req.getId()).orElseGet(Customer::new);

        c.setId(req.getId());
        c.setName(req.getName());
        c.setEmail(req.getEmail());
        c.setMobile(req.getMobile());
        c.setAddress(req.getAddress());
        c.setRole(com.telecom.customer.entity.UserRole.CUSTOMER);

        repo.save(c);
        return toResponse(c);
    }

    @Override
    public CustomerResponse getById(Long id) {
        Customer c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
        return toResponse(c);
    }

    @Override
    public CustomerResponse update(Long id, CustomerUpdateRequest req) {
        Customer c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));

        c.setName(req.getName());
        c.setMobile(req.getMobile());
        c.setAddress(req.getAddress());

        repo.save(c);
        return toResponse(c);
    }

    @Override
    public CustomerResponse assignPlan(Long id, AssignPlanRequest req) {
        Customer c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));

        c.setActivePlanId(req.getPlanId());
        repo.save(c);
        return toResponse(c);
    }

    private CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(
                c.getId(), c.getName(), c.getEmail(), c.getMobile(),
                c.getAddress(), c.getRole(), c.getActivePlanId()
        );
    }

	
}
