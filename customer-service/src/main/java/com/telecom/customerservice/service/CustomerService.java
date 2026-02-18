package com.telecom.customerservice.service;

import com.telecom.customerservice.dto.AggregatedProfileResponse;
import com.telecom.customerservice.dto.CustomerRequest;
import com.telecom.customerservice.dto.CustomerResponse;
import com.telecom.customerservice.entity.Customer;
import com.telecom.customerservice.exception.NotFoundException;
import com.telecom.customerservice.repository.CustomerRepository;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CustomerService {

  private final CustomerRepository customerRepository;
  private final RestTemplate restTemplate = new RestTemplate();

  @Value("${service.plan.url:http://localhost:8082}")
  private String planServiceUrl;

  @Value("${service.recharge.url:http://localhost:8083}")
  private String rechargeServiceUrl;

  public CustomerService(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  public CustomerResponse create(CustomerRequest request) {
    Customer customer = new Customer();
    mapToEntity(customer, request);
    return mapToResponse(customerRepository.save(customer));
  }

  public CustomerResponse getById(Long id) {
    return mapToResponse(customerRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Customer not found: " + id)));
  }

  public CustomerResponse update(Long id, CustomerRequest request) {
    Customer customer = customerRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Customer not found: " + id));
    mapToEntity(customer, request);
    return mapToResponse(customerRepository.save(customer));
  }

  public AggregatedProfileResponse aggregate(Long customerId, Long planId) {
    CustomerResponse customer = getById(customerId);
    Map<String, Object> plan = restTemplate.getForObject(planServiceUrl + "/api/plans/" + planId, Map.class);
    List<Map<String, Object>> usage = restTemplate.exchange(
        rechargeServiceUrl + "/api/recharges/usage/" + customerId,
        HttpMethod.GET,
        null,
        new ParameterizedTypeReference<List<Map<String, Object>>>() {
        }
    ).getBody();
    return new AggregatedProfileResponse(customer, plan == null ? Collections.emptyMap() : plan, usage == null ? Collections.emptyList() : usage);
  }

  private void mapToEntity(Customer customer, CustomerRequest request) {
    customer.setName(request.name());
    customer.setEmail(request.email());
    customer.setPhone(request.phone());
    customer.setActivePlanType(request.activePlanType());
  }

  private CustomerResponse mapToResponse(Customer c) {
    return new CustomerResponse(c.getId(), c.getName(), c.getEmail(), c.getPhone(), c.getActivePlanType(), c.getCreatedAt());
  }
}
