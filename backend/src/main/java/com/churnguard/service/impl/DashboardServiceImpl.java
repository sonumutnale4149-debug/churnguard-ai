package com.churnguard.service.impl;

import com.churnguard.dto.response.DashboardResponse;
import com.churnguard.enums.CustomerStatus;
import com.churnguard.enums.SubscriptionStatus;
import com.churnguard.repository.CustomerRepository;
import com.churnguard.repository.SubscriptionRepository;
import com.churnguard.service.DashboardService;
import org.springframework.stereotype.Service;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final CustomerRepository customerRepository;
    private final SubscriptionRepository subscriptionRepository;

    public DashboardServiceImpl(CustomerRepository customerRepository,
                                SubscriptionRepository subscriptionRepository) {

        this.customerRepository = customerRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    @Override
    public DashboardResponse getDashboardSummary() {

        return DashboardResponse.builder()
                .totalCustomers(customerRepository.count())
                .activeCustomers(customerRepository.countByStatus(CustomerStatus.ACTIVE))
                .inactiveCustomers(customerRepository.countByStatus(CustomerStatus.INACTIVE))
                .totalRevenue(subscriptionRepository.getTotalRevenue())
                .activeSubscriptions(subscriptionRepository.countByStatus(SubscriptionStatus.ACTIVE))
                .expiredSubscriptions(subscriptionRepository.countByStatus(SubscriptionStatus.EXPIRED))
                .expiringSoon(0)
                .autoRenewEnabled(subscriptionRepository.countByAutoRenewTrue())
                .autoRenewDisabled(subscriptionRepository.countByAutoRenewFalse())
                .build();
    }
}