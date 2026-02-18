package com.telecom.customer.service;

import com.telecom.customer.dto.AssignPlanRequest;
import com.telecom.customer.dto.CustomerResponse;
import com.telecom.customer.dto.CustomerUpdateRequest;
import com.telecom.customer.dto.CustomerInitRequest;

public interface CustomerService {
    CustomerResponse getById(Long id);
    CustomerResponse update(Long id, CustomerUpdateRequest req);
    CustomerResponse assignPlan(Long id, AssignPlanRequest req);
    CustomerResponse init(CustomerInitRequest req);

}

