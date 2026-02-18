package com.telecom.rechargeservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record RechargeRequest(@NotNull Long customerId, @NotNull @Positive BigDecimal amount) {}
