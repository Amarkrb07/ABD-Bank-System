package com.abd.bank_customer_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.abd.bank_customer_service.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
