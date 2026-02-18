package com.telecom.customerservice.dto;

import java.util.List;
import java.util.Map;

public record AggregatedProfileResponse(
    CustomerResponse customer,
    Map<String, Object> activePlan,
    List<Map<String, Object>> usageHistory
) {}
