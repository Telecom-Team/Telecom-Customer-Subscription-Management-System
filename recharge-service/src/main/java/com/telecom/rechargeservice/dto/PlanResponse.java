package com.telecom.rechargeservice.dto;

import java.math.BigDecimal;

public record PlanResponse(Long id, String name, String type, BigDecimal price, Integer dataLimitMb) {}
