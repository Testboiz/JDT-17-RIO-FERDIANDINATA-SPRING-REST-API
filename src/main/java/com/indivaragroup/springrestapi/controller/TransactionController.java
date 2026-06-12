package com.indivaragroup.springrestapi.controller;

import com.indivaragroup.springrestapi.entity.Transaction;
import com.indivaragroup.springrestapi.entity.enums.TransactionType;
import com.indivaragroup.springrestapi.service.TransactionService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@AllArgsConstructor
public class TransactionController {
  TransactionService transactionService;

  @GetMapping("/api/transactions")
  public ResponseEntity<Page<Transaction>> getTransactions(Pageable pageable, @RequestParam(required = false) String type){
    if (type == null) {
      return ResponseEntity.ok(transactionService.getAllTransaction(pageable));
    } else {
      return ResponseEntity.ok(transactionService.getAllByType(pageable, TransactionType.valueOf(type)));
    }
  }

  @GetMapping("/api/transactions/{id}")
  public ResponseEntity<Page<Transaction>> getTransactionsById(@PathVariable UUID id, Pageable pageable){
    return ResponseEntity.ok(transactionService.getAllByAccount(pageable, id));
  }
}
