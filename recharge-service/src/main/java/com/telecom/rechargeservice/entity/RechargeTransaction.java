package com.telecom.rechargeservice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "recharge_transactions")
public class RechargeTransaction {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private Long customerId;
  private BigDecimal amount;
  private Integer usageConsumedMb;
  private LocalDateTime transactionTime = LocalDateTime.now();

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getCustomerId() { return customerId; }
  public void setCustomerId(Long customerId) { this.customerId = customerId; }
  public BigDecimal getAmount() { return amount; }
  public void setAmount(BigDecimal amount) { this.amount = amount; }
  public Integer getUsageConsumedMb() { return usageConsumedMb; }
  public void setUsageConsumedMb(Integer usageConsumedMb) { this.usageConsumedMb = usageConsumedMb; }
  public LocalDateTime getTransactionTime() { return transactionTime; }
  public void setTransactionTime(LocalDateTime transactionTime) { this.transactionTime = transactionTime; }
}
