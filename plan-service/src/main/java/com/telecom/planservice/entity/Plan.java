package com.telecom.planservice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "telecom_plans")
public class Plan {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private PlanType type;

  @Column(nullable = false)
  private BigDecimal price;

  @Column(nullable = false)
  private Integer dataLimitMb;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public PlanType getType() { return type; }
  public void setType(PlanType type) { this.type = type; }
  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }
  public Integer getDataLimitMb() { return dataLimitMb; }
  public void setDataLimitMb(Integer dataLimitMb) { this.dataLimitMb = dataLimitMb; }
}
