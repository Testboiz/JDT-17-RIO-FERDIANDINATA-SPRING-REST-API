package com.indivaragroup.springrestapi.service;

import com.indivaragroup.springrestapi.entity.Account;
import com.indivaragroup.springrestapi.entity.Transaction;
import com.indivaragroup.springrestapi.entity.enums.TransactionType;
import com.indivaragroup.springrestapi.repository.TransactionRepository;
import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@Component
public class TransactionService {
  private final TransactionRepository transactionRepository;

  public void recordTransaction(TransactionType type, BigDecimal amount,
                                Account source, @Nullable Account destination){
    Transaction transaction = new Transaction();
    transaction.setTransactionType(type);
    transaction.setAmount(amount);
    transaction.setSourceTransaction(source.getAccountId());
    if (destination != null) {
      transaction.setDestinationTransaction(destination.getAccountId());
    }
    transactionRepository.save(transaction);
  }

  public void recordTransaction(TransactionType type, BigDecimal amount, Account source){
    recordTransaction(type, amount, source, null);
  }

  public Page<Transaction> getAllTransaction(Pageable pageable){
    return transactionRepository.findAll(pageable);
  }

  public Page<Transaction> getAllByAccount(Pageable pageable, UUID id){
    return transactionRepository.findBySourceTransaction(id, pageable);
  }

  public Page<Transaction> getAllByType(Pageable pageable, TransactionType type){
    return transactionRepository.findByTransactionType(type,pageable);
  }

}
