package com.indivaragroup.springrestapi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "mst_account", schema = "jdt-spring-boot")
@Getter
@Setter
@NoArgsConstructor
public class Account {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "account_id", insertable = false, updatable = false)
  private UUID accountId;

  @Column(name = "account_number", insertable = false, updatable = false)
  @Generated(event = EventType.INSERT)
  private String accountNumber;

  @Column(name = "balance")
  private BigDecimal balance;

  @Column(name = "customer_id")
  private UUID customerId;

}
