package com.telecom.customer.dto;

import jakarta.validation.constraints.NotNull;

public class AssignPlanRequest {

    @NotNull
    private Long planId;

    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }
}
