package com.indivaragroup.springrestapi.service;

import com.indivaragroup.springrestapi.entity.Account;
import com.indivaragroup.springrestapi.entity.enums.TransactionType;
import com.indivaragroup.springrestapi.exception.ForbiddenActionException;
import com.indivaragroup.springrestapi.exception.InsufficientBalanceException;
import com.indivaragroup.springrestapi.exception.NotFoundException;
import com.indivaragroup.springrestapi.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public class AccountService {
  private final AccountRepository accountRepository;
  private final TransactionService transactionService;
  @Value("${fees.admin}")
  private BigDecimal adminRate;

  public AccountService(AccountRepository accountRepository, TransactionService transactionService) {
    this.accountRepository = accountRepository;
    this.transactionService = transactionService;
  }

  public Account create(UUID customerId){
    Account account = new Account();
    account.setCustomerId(customerId);
    account.setBalance(BigDecimal.ZERO);
    return accountRepository.save(account);
  }

  public Account getAccount(UUID accountId){
    return accountRepository.findById(accountId).orElseThrow(() -> new NotFoundException("Account Not Found"));
  }

  @Transactional
  public Account addBalance(UUID accountId, BigDecimal topUp){
    Account account = getAccount(accountId);
    account.setBalance(account.getBalance().add(topUp));
    transactionService.recordTransaction(TransactionType.topup, topUp, account);
    return accountRepository.save(account);
  }

  @Transactional
  public void transfer(UUID accountFromId, UUID accountToId, BigDecimal transferValue){
    if (accountFromId.equals(accountToId)){
      throw new ForbiddenActionException("Not allowed to transfer to yourself");
    }
    if (transferValue.compareTo(BigDecimal.valueOf(10000)) < 0){
      throw new ForbiddenActionException("Not enough value to transfer");
    }
    Account accountFrom = getAccount(accountFromId);
    Account accountTo = getAccount(accountToId);
    if (accountFrom.getBalance().compareTo(transferValue.add(adminRate)) >= 0){
      accountTo.setBalance(accountTo.getBalance().add(transferValue));
      accountFrom.setBalance(accountFrom.getBalance().subtract(transferValue.add(adminRate)));
      transactionService.recordTransaction(TransactionType.transfer_out, adminRate, accountFrom);
      transactionService.recordTransaction(TransactionType.transfer_in, transferValue, accountFrom, accountTo);
      transactionService.recordTransaction(TransactionType.transfer_out, transferValue, accountFrom, accountTo);
    } else {
      throw new InsufficientBalanceException("Insufficient Balance");
    }
    accountRepository.save(accountFrom);
    accountRepository.save(accountTo);
  }

  @Transactional
  public Account withdraw(UUID accountId, BigDecimal withdraw){
    Account account = getAccount(accountId);

    if (account.getBalance().compareTo(withdraw) >= 0){
      account.setBalance(account.getBalance().subtract(withdraw));
      transactionService.recordTransaction(TransactionType.withdrawal, withdraw, account);
      return accountRepository.save(account);
    } else {
      throw new InsufficientBalanceException("Insufficient Balance");
    }
  }
}
