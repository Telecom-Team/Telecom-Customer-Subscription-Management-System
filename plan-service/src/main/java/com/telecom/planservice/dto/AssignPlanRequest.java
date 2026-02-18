package com.telecom.planservice.dto;

import jakarta.validation.constraints.NotNull;

public record AssignPlanRequest(@NotNull Long customerId, @NotNull Long planId) {}
