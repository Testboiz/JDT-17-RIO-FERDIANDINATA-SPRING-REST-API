package com.indivaragroup.springrestapi.controller;

import com.indivaragroup.springrestapi.entity.Account;
import com.indivaragroup.springrestapi.exception.ForbiddenActionException;
import com.indivaragroup.springrestapi.exception.InsufficientBalanceException;
import com.indivaragroup.springrestapi.exception.NotFoundException;
import com.indivaragroup.springrestapi.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.math.BigDecimal;
import java.net.URI;
import java.util.Map;
import java.util.UUID;

@RestController
@AllArgsConstructor
public class AccountController {
  AccountService accountService;
  @PostMapping("/api/accounts/create")
  public ResponseEntity<Void> createAccount(@RequestParam UUID id){
    Account account =  accountService.create(id);
    URI location = ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/accounts/{id}")
      .buildAndExpand(account.getAccountId())
      .toUri();
    return ResponseEntity.created(location).build();
  }

  @GetMapping("/api/accounts/{id}/balance")
  public ResponseEntity<Map<String, BigDecimal>> getCustomerById(@PathVariable UUID id){
    return ResponseEntity.ok(Map.of("balance",accountService.getAccount(id).getBalance()));
  }

  @PostMapping("/api/accounts/{id}/topup")
  public ResponseEntity<Map<String, BigDecimal>> topUpBalance(@PathVariable UUID id, @RequestBody Map<String, BigDecimal> amount){
    BigDecimal topUpAmount = amount.get("amount");
    if (topUpAmount == null){
      throw new IllegalArgumentException("Invalid body");
    }
    if (topUpAmount.compareTo(BigDecimal.ZERO) <= 0){
      throw new ForbiddenActionException("Not allowed to top up negative value or zero");
    }
    Account account = accountService.addBalance(id, topUpAmount);
    return ResponseEntity.ok(Map.of("balance", account.getBalance()));
  }

  @PostMapping("/api/accounts/{from}/transfer/{to}")
  public ResponseEntity<Void> transfer(@PathVariable UUID from, @PathVariable UUID to, @RequestBody Map<String, BigDecimal> amount ){
    BigDecimal transferAmount = amount.get("amount");
    if (transferAmount == null){
      throw new IllegalArgumentException("Invalid body");
    }
    if (transferAmount.compareTo(BigDecimal.ZERO) <= 0){
      throw new ForbiddenActionException("Not allowed to top up negative value or zero");
    }

    accountService.transfer(from, to, transferAmount);
    return ResponseEntity.ok().build();
  }

  @PostMapping("/api/accounts/{id}/withdraw")
  public ResponseEntity<Map<String, BigDecimal>> withdrawBalance(@PathVariable UUID id, @RequestBody Map<String, BigDecimal> amount){
    BigDecimal withdrawAmount = amount.get("amount");
    if (withdrawAmount == null){
      throw new IllegalArgumentException("Invalid body");
    }
    if (withdrawAmount.compareTo(BigDecimal.ZERO) <= 0){
      throw new ForbiddenActionException("Not allowed to top up negative value or zero");
    }

    Account account = accountService.withdraw(id, withdrawAmount);
    return ResponseEntity.ok(Map.of("balance", account.getBalance()));
  }

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<Map<String, String>> handleNotFound(NotFoundException e){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
  }

  @ExceptionHandler(ForbiddenActionException.class)
  public ResponseEntity<Map<String, String>> handleForbidden(ForbiddenActionException e){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException e){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
  }

  @ExceptionHandler(InsufficientBalanceException.class)
  public ResponseEntity<Map<String, String>> handleInsufficientBalance(InsufficientBalanceException e){
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
  }

}
