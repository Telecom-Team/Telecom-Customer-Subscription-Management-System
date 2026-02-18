package com.telecom.rechargeservice.client;

import com.telecom.rechargeservice.dto.PlanResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "plan-service")
public interface PlanServiceClient {

  @GetMapping("/api/plans/{id}")
  PlanResponse getPlanById(@PathVariable("id") Long planId);
}
