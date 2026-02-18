package com.telecom.complaintservice.controller;

import com.telecom.complaintservice.dto.ComplaintRequest;
import com.telecom.complaintservice.dto.ComplaintResponse;
import com.telecom.complaintservice.service.ComplaintService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

  private final ComplaintService complaintService;

  public ComplaintController(ComplaintService complaintService) {
    this.complaintService = complaintService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ComplaintResponse raiseTicket(@RequestBody @Valid ComplaintRequest request) {
    return complaintService.raise(request);
  }

  @GetMapping("/{ticketId}")
  public ComplaintResponse trackTicket(@PathVariable Long ticketId) {
    return complaintService.track(ticketId);
  }
}
