package com.telecom.customer.controller;

import com.telecom.customer.dto.AssignPlanRequest;
import com.telecom.customer.dto.CustomerInitRequest;
import com.telecom.customer.dto.CustomerResponse;
import com.telecom.customer.dto.CustomerUpdateRequest;
import com.telecom.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody CustomerUpdateRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    @PutMapping("/{id}/plan")
    public ResponseEntity<CustomerResponse> assignPlan(@PathVariable Long id,
                                                       @Valid @RequestBody AssignPlanRequest req) {
        return ResponseEntity.ok(service.assignPlan(id, req));
    }
    
    @PostMapping("/init")
    public ResponseEntity<CustomerResponse> init(@Valid @RequestBody CustomerInitRequest req) {
        return ResponseEntity.ok(service.init(req));
    }

}
