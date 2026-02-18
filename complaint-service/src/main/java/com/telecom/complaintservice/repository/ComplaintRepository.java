package com.telecom.complaintservice.repository;

import com.telecom.complaintservice.entity.ComplaintTicket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplaintRepository extends JpaRepository<ComplaintTicket, Long> {
}
