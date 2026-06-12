package com.indivaragroup.springrestapi.repository;

import com.indivaragroup.springrestapi.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}
