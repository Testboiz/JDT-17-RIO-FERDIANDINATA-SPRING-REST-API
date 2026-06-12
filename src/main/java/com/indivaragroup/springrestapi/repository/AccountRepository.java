package com.indivaragroup.springrestapi.repository;

import com.indivaragroup.springrestapi.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
}
