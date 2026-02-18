package com.telecom.planservice.controller;

import com.telecom.planservice.dto.*;
import com.telecom.planservice.service.PlanService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/plans")
public class PlanController {

  private final PlanService planService;

  public PlanController(PlanService planService) {
    this.planService = planService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public PlanResponse createPlan(@RequestBody @Valid PlanRequest request) {
    return planService.create(request);
  }

  @GetMapping
  public List<PlanResponse> availablePlans() {
    return planService.getAll();
  }

  @GetMapping("/{id}")
  public PlanResponse getById(@PathVariable Long id) {
    return planService.getById(id);
  }

  @PostMapping("/assign")
  public AssignedPlanResponse assignPlan(@RequestBody @Valid AssignPlanRequest request) {
    return planService.assignPlan(request);
  }
}
