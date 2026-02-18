package com.telecom.rechargeservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record UsageRequest(@NotNull Long customerId, @NotNull @Positive Integer consumedMb) {}
