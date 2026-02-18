package com.telecom.customerservice.dto;

import java.time.LocalDateTime;

public record CustomerResponse(
    Long id,
    String name,
    String email,
    String phone,
    String activePlanType,
    LocalDateTime createdAt
) {}
