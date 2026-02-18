package com.telecom.planservice.service;

import com.telecom.planservice.dto.*;
import com.telecom.planservice.entity.Plan;
import com.telecom.planservice.exception.NotFoundException;
import com.telecom.planservice.repository.PlanRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PlanService {

  private final PlanRepository planRepository;

  public PlanService(PlanRepository planRepository) {
    this.planRepository = planRepository;
  }

  public PlanResponse create(PlanRequest request) {
    Plan plan = new Plan();
    plan.setName(request.name());
    plan.setType(request.type());
    plan.setPrice(request.price());
    plan.setDataLimitMb(request.dataLimitMb());
    return map(planRepository.save(plan));
  }

  public List<PlanResponse> getAll() {
    return planRepository.findAll().stream().map(this::map).toList();
  }

  public PlanResponse getById(Long id) {
    return map(planRepository.findById(id).orElseThrow(() -> new NotFoundException("Plan not found: " + id)));
  }

  public AssignedPlanResponse assignPlan(AssignPlanRequest request) {
    planRepository.findById(request.planId()).orElseThrow(() -> new NotFoundException("Plan not found: " + request.planId()));
    return new AssignedPlanResponse(request.customerId(), request.planId(), "ASSIGNED");
  }

  private PlanResponse map(Plan plan) {
    return new PlanResponse(plan.getId(), plan.getName(), plan.getType(), plan.getPrice(), plan.getDataLimitMb());
  }
}
