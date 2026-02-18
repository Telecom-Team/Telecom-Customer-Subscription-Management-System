package com.telecom.planservice.dto;

import com.telecom.planservice.entity.PlanType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record PlanRequest(
    @NotBlank String name,
    @NotNull PlanType type,
    @NotNull @Positive BigDecimal price,
    @NotNull @Positive Integer dataLimitMb
) {}
