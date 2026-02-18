package com.telecom.planservice.dto;

import com.telecom.planservice.entity.PlanType;
import java.math.BigDecimal;

public record PlanResponse(Long id, String name, PlanType type, BigDecimal price, Integer dataLimitMb) {}
