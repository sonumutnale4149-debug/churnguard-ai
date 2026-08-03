package com.churnguard.repository;

import com.churnguard.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

import com.churnguard.enums.SubscriptionStatus;

public interface SubscriptionRepository
        extends JpaRepository<Subscription, Long> {
                List<Subscription> findByCustomerId(Long customerId);

                long countByStatus(com.churnguard.enums.SubscriptionStatus status);

long countByAutoRenewTrue();

long countByAutoRenewFalse();

@Query("SELECT COALESCE(SUM(s.monthlyFee),0) FROM Subscription s")
Double getTotalRevenue();

@Query("""
SELECT AVG(s.monthlyFee)
FROM Subscription s
WHERE s.status = com.churnguard.enums.SubscriptionStatus.ACTIVE
""")
Double getAverageRevenue();

List<Subscription> findByEndDateBetween(
        LocalDate startDate,
        LocalDate endDate);

        List<Subscription> findByStatus(SubscriptionStatus status);



}