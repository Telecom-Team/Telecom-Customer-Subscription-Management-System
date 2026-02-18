package com.telecom.rechargeservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RechargeResponse(Long id, Long customerId, BigDecimal amount, Integer usageConsumedMb, LocalDateTime transactionTime, String planStatus) {}
