package com.telecom.complaintservice.dto;

import com.telecom.complaintservice.entity.TicketStatus;
import java.time.LocalDateTime;

public record ComplaintResponse(Long id, Long customerId, String issue, TicketStatus status, LocalDateTime createdAt) {}
