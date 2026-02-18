package com.telecom.complaintservice.service;

import com.telecom.complaintservice.dto.ComplaintRequest;
import com.telecom.complaintservice.dto.ComplaintResponse;
import com.telecom.complaintservice.entity.ComplaintTicket;
import com.telecom.complaintservice.exception.NotFoundException;
import com.telecom.complaintservice.repository.ComplaintRepository;
import org.springframework.stereotype.Service;

@Service
public class ComplaintService {

  private final ComplaintRepository complaintRepository;

  public ComplaintService(ComplaintRepository complaintRepository) {
    this.complaintRepository = complaintRepository;
  }

  public ComplaintResponse raise(ComplaintRequest request) {
    ComplaintTicket ticket = new ComplaintTicket();
    ticket.setCustomerId(request.customerId());
    ticket.setIssue(request.issue());
    return map(complaintRepository.save(ticket));
  }

  public ComplaintResponse track(Long ticketId) {
    return map(complaintRepository.findById(ticketId)
        .orElseThrow(() -> new NotFoundException("Ticket not found: " + ticketId)));
  }

  private ComplaintResponse map(ComplaintTicket t) {
    return new ComplaintResponse(t.getId(), t.getCustomerId(), t.getIssue(), t.getStatus(), t.getCreatedAt());
  }
}
