package com.churnguard.service.impl;

import com.churnguard.dto.response.RevenueReportResponse;
import com.churnguard.repository.SubscriptionRepository;
import com.churnguard.service.ReportService;
import org.springframework.stereotype.Service;

import com.churnguard.dto.response.TopCustomerResponse;
import com.churnguard.entity.Customer;
import com.churnguard.repository.CustomerRepository;
import java.util.List;

import com.churnguard.dto.response.ExpiringSubscriptionResponse;
import com.churnguard.entity.Subscription;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import com.churnguard.dto.response.ExpiredSubscriptionResponse;
import com.churnguard.enums.SubscriptionStatus;
import com.churnguard.dto.response.SubscriptionStatusReportResponse;

@Service
public class ReportServiceImpl implements ReportService {

    private final SubscriptionRepository subscriptionRepository;
    private final CustomerRepository customerRepository;   // <-- Add here

    public ReportServiceImpl(
            SubscriptionRepository subscriptionRepository,
            CustomerRepository customerRepository) {

        this.subscriptionRepository = subscriptionRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public RevenueReportResponse getRevenueReport() {

        Double totalRevenue = subscriptionRepository.getTotalRevenue();
        Long activeSubscriptions =
                subscriptionRepository.countByStatus(
                        com.churnguard.enums.SubscriptionStatus.ACTIVE);

        Double averageRevenue = subscriptionRepository.getAverageRevenue();

        return RevenueReportResponse.builder()
                .totalRevenue(totalRevenue == null ? 0.0 : totalRevenue)
                .activeSubscriptions(activeSubscriptions)
                .averageRevenuePerSubscription(
                        averageRevenue == null ? 0.0 : averageRevenue)
                .build();
    }

    @Override
public List<TopCustomerResponse> getTopCustomers() {

    return customerRepository.findAllByOrderByMonthlyFeeDesc()
            .stream()
            .map(customer -> TopCustomerResponse.builder()
                    .customerId(customer.getId())
                    .customerName(customer.getCustomerName())
                    .companyName(customer.getCompanyName())
                    .monthlyFee(customer.getMonthlyFee())
                    .build())
            .toList();
}

@Override
public List<ExpiringSubscriptionResponse> getExpiringSubscriptions() {

    LocalDate today = LocalDate.now();
    LocalDate next30Days = today.plusDays(30);

    return subscriptionRepository
            .findByEndDateBetween(today, next30Days)
            .stream()
            .map(subscription -> ExpiringSubscriptionResponse.builder()
                    .subscriptionId(subscription.getId())
                    .customerName(subscription.getCustomer().getCustomerName())
                    .planName(subscription.getPlanName())
                    .endDate(subscription.getEndDate())
                    .daysRemaining(
                            ChronoUnit.DAYS.between(
                                    today,
                                    subscription.getEndDate()))
                    .build())
            .toList();
}

@Override
public List<ExpiredSubscriptionResponse> getExpiredSubscriptions() {

    return subscriptionRepository
            .findByStatus(SubscriptionStatus.EXPIRED)
            .stream()
            .map(subscription -> ExpiredSubscriptionResponse.builder()
                    .subscriptionId(subscription.getId())
                    .customerName(subscription.getCustomer().getCustomerName())
                    .planName(subscription.getPlanName())
                    .endDate(subscription.getEndDate())
                    .status(subscription.getStatus().name())
                    .build())
            .toList();
}


@Override
public SubscriptionStatusReportResponse getSubscriptionStatusReport() {

    long active =
            subscriptionRepository.countByStatus(
                    SubscriptionStatus.ACTIVE);

    long expired =
            subscriptionRepository.countByStatus(
                    SubscriptionStatus.EXPIRED);

    long cancelled =
            subscriptionRepository.countByStatus(
                    SubscriptionStatus.CANCELLED);

    return SubscriptionStatusReportResponse.builder()
            .active(active)
            .expired(expired)
            .cancelled(cancelled)
            .build();
}
}