package com.indivaragroup.springrestapi.repository;

import com.indivaragroup.springrestapi.entity.Transaction;
import com.indivaragroup.springrestapi.entity.enums.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> ,PagingAndSortingRepository<Transaction, UUID> {
  Page<Transaction> findBySourceTransaction(UUID id, Pageable pageable);
  Page<Transaction> findByTransactionType(TransactionType type, Pageable pageable);
}
