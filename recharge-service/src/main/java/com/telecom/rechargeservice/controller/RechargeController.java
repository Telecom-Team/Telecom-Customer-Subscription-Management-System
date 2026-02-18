package com.telecom.rechargeservice.controller;

import com.telecom.rechargeservice.dto.RechargeRequest;
import com.telecom.rechargeservice.dto.RechargeResponse;
import com.telecom.rechargeservice.dto.UsageRequest;
import com.telecom.rechargeservice.service.RechargeService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recharges")
public class RechargeController {

  private final RechargeService rechargeService;

  public RechargeController(RechargeService rechargeService) {
    this.rechargeService = rechargeService;
  }

  @PostMapping("/plan/{planId}")
  public RechargeResponse recharge(@PathVariable Long planId, @RequestBody @Valid RechargeRequest request) {
    return rechargeService.recharge(planId, request);
  }

  @PostMapping("/usage")
  public RechargeResponse deductUsage(@RequestBody @Valid UsageRequest request) {
    return rechargeService.deductUsage(request);
  }

  @GetMapping("/usage/{customerId}")
  public List<RechargeResponse> usageDetails(@PathVariable Long customerId) {
    return rechargeService.getUsage(customerId);
  }
}
