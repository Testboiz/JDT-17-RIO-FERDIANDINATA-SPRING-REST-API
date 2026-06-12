package com.indivaragroup.springrestapi.entity;

import com.indivaragroup.springrestapi.entity.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.generator.EventType;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "trx_transactions", schema = "jdt-spring-boot")
@Getter
@Setter
@NoArgsConstructor
public class Transaction {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "transaction_id", insertable = false, updatable = false)
  private UUID transactionId;

  @Column(name = "transaction_type")
  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  private TransactionType transactionType;

  @Column(name = "amount")
  private BigDecimal amount;

  @Column(name = "transaction_date")
  @Generated(event = EventType.INSERT)
  private Instant transactionDate;

  @Column(name = "source_account")
  private UUID sourceTransaction;

  @Column(name = "destination_account")
  private UUID destinationTransaction;
}
