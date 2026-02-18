package com.telecom.rechargeservice.service;

import com.telecom.rechargeservice.client.PlanServiceClient;
import com.telecom.rechargeservice.dto.*;
import com.telecom.rechargeservice.entity.RechargeTransaction;
import com.telecom.rechargeservice.repository.RechargeRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RechargeService {

  private final RechargeRepository rechargeRepository;
  private final PlanServiceClient planServiceClient;

  public RechargeService(RechargeRepository rechargeRepository, PlanServiceClient planServiceClient) {
    this.rechargeRepository = rechargeRepository;
    this.planServiceClient = planServiceClient;
  }

  @CircuitBreaker(name = "planService", fallbackMethod = "fallbackPlanStatus")
  public RechargeResponse recharge(Long planId, RechargeRequest request) {
    PlanResponse plan = planServiceClient.getPlanById(planId);
    RechargeTransaction tx = new RechargeTransaction();
    tx.setCustomerId(request.customerId());
    tx.setAmount(request.amount());
    tx.setUsageConsumedMb(0);
    RechargeTransaction saved = rechargeRepository.save(tx);
    return map(saved, "Plan verified: " + plan.name());
  }

  public RechargeResponse deductUsage(UsageRequest request) {
    RechargeTransaction tx = new RechargeTransaction();
    tx.setCustomerId(request.customerId());
    tx.setAmount(java.math.BigDecimal.ZERO);
    tx.setUsageConsumedMb(request.consumedMb());
    return map(rechargeRepository.save(tx), "Usage deducted");
  }

  public List<RechargeResponse> getUsage(Long customerId) {
    return rechargeRepository.findByCustomerIdOrderByTransactionTimeDesc(customerId)
        .stream()
        .map(tx -> map(tx, "History"))
        .toList();
  }

  public RechargeResponse fallbackPlanStatus(Long planId, RechargeRequest request, Throwable throwable) {
    RechargeTransaction tx = new RechargeTransaction();
    tx.setCustomerId(request.customerId());
    tx.setAmount(request.amount());
    tx.setUsageConsumedMb(0);
    return map(rechargeRepository.save(tx), "Plan service unavailable. Recharge queued");
  }

  private RechargeResponse map(RechargeTransaction tx, String planStatus) {
    return new RechargeResponse(tx.getId(), tx.getCustomerId(), tx.getAmount(), tx.getUsageConsumedMb(), tx.getTransactionTime(), planStatus);
  }
}
