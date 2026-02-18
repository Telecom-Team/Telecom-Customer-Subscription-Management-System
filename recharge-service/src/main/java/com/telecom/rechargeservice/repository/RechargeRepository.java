package com.telecom.rechargeservice.repository;

import com.telecom.rechargeservice.entity.RechargeTransaction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RechargeRepository extends JpaRepository<RechargeTransaction, Long> {
  List<RechargeTransaction> findByCustomerIdOrderByTransactionTimeDesc(Long customerId);
}
