package com.churnguard.repository;

import com.churnguard.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByEmail(String email);

    Optional<Customer> findByEmail(String email);

    List<Customer> findByCustomerNameContainingIgnoreCase(String customerName);

    long countByStatus(com.churnguard.enums.CustomerStatus status);

    List<Customer> findAllByOrderByMonthlyFeeDesc();

}