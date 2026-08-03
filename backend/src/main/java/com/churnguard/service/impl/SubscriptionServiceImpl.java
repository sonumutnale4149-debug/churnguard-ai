package com.churnguard.service.impl;

import com.churnguard.dto.request.SubscriptionRequest;
import com.churnguard.dto.response.SubscriptionResponse;
import com.churnguard.entity.Customer;
import com.churnguard.entity.Subscription;
import com.churnguard.exception.CustomerNotFoundException;
import com.churnguard.repository.CustomerRepository;
import com.churnguard.repository.SubscriptionRepository;
import com.churnguard.service.SubscriptionService;
import org.springframework.stereotype.Service;
import com.churnguard.enums.SubscriptionStatus;

import java.util.List;



@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final CustomerRepository customerRepository;

    public SubscriptionServiceImpl(SubscriptionRepository subscriptionRepository,
                                   CustomerRepository customerRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public SubscriptionResponse createSubscription(SubscriptionRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with ID: " + request.getCustomerId()));

        Subscription subscription = Subscription.builder()
                .planName(request.getPlanName())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .monthlyFee(request.getMonthlyFee())
                .autoRenew(request.getAutoRenew())
                .status(request.getStatus())
                .customer(customer)
                .build();

        Subscription savedSubscription = subscriptionRepository.save(subscription);

        return SubscriptionResponse.builder()
                .id(savedSubscription.getId())
                .planName(savedSubscription.getPlanName())
                .startDate(savedSubscription.getStartDate())
                .endDate(savedSubscription.getEndDate())
                .monthlyFee(savedSubscription.getMonthlyFee())
                .autoRenew(savedSubscription.getAutoRenew())
                .status(savedSubscription.getStatus())
                .customerId(customer.getId())
                .customerName(customer.getCustomerName())
                .build();
    }

    @Override
public List<SubscriptionResponse> getAllSubscriptions() {

    return subscriptionRepository.findAll()
            .stream()
            .map(subscription -> SubscriptionResponse.builder()
                    .id(subscription.getId())
                    .planName(subscription.getPlanName())
                    .startDate(subscription.getStartDate())
                    .endDate(subscription.getEndDate())
                    .monthlyFee(subscription.getMonthlyFee())
                    .autoRenew(subscription.getAutoRenew())
                    .status(subscription.getStatus())
                    .customerId(subscription.getCustomer().getId())
                    .customerName(subscription.getCustomer().getCustomerName())
                    .build())
            .toList();
}

@Override
public SubscriptionResponse getSubscriptionById(Long id) {

    Subscription subscription = subscriptionRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Subscription not found with ID: " + id));

    return SubscriptionResponse.builder()
            .id(subscription.getId())
            .planName(subscription.getPlanName())
            .startDate(subscription.getStartDate())
            .endDate(subscription.getEndDate())
            .monthlyFee(subscription.getMonthlyFee())
            .autoRenew(subscription.getAutoRenew())
            .status(subscription.getStatus())
            .customerId(subscription.getCustomer().getId())
            .customerName(subscription.getCustomer().getCustomerName())
            .build();
}

@Override
public SubscriptionResponse updateSubscription(Long id, SubscriptionRequest request) {

    Subscription subscription = subscriptionRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Subscription not found with ID: " + id));

    Customer customer = customerRepository.findById(request.getCustomerId())
            .orElseThrow(() ->
                    new RuntimeException("Customer not found"));

    subscription.setPlanName(request.getPlanName());
    subscription.setStartDate(request.getStartDate());
    subscription.setEndDate(request.getEndDate());
    subscription.setMonthlyFee(request.getMonthlyFee());
    subscription.setAutoRenew(request.getAutoRenew());
    subscription.setStatus(request.getStatus());
    subscription.setCustomer(customer);

    Subscription updated = subscriptionRepository.save(subscription);

    return SubscriptionResponse.builder()
            .id(updated.getId())
            .planName(updated.getPlanName())
            .startDate(updated.getStartDate())
            .endDate(updated.getEndDate())
            .monthlyFee(updated.getMonthlyFee())
            .autoRenew(updated.getAutoRenew())
            .status(updated.getStatus())
            .customerId(updated.getCustomer().getId())
            .customerName(updated.getCustomer().getCustomerName())
            .build();
}

@Override
public void deleteSubscription(Long id) {

    Subscription subscription = subscriptionRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Subscription not found with ID: " + id));

    subscriptionRepository.delete(subscription);
}

@Override
public List<SubscriptionResponse> getSubscriptionsByCustomer(Long customerId) {

    Customer customer = customerRepository.findById(customerId)
            .orElseThrow(() ->
                    new RuntimeException("Customer not found with ID: " + customerId));

    List<Subscription> subscriptions =
            subscriptionRepository.findByCustomerId(customerId);

    return subscriptions.stream()
            .map(subscription -> SubscriptionResponse.builder()
                    .id(subscription.getId())
                    .planName(subscription.getPlanName())
                    .startDate(subscription.getStartDate())
                    .endDate(subscription.getEndDate())
                    .monthlyFee(subscription.getMonthlyFee())
                    .autoRenew(subscription.getAutoRenew())
                    .status(subscription.getStatus())
                    .customerId(customer.getId())
                    .customerName(customer.getCustomerName())
                    .build())
            .toList();
}

@Override
public SubscriptionResponse renewSubscription(Long subscriptionId, int months) {

    Subscription subscription = subscriptionRepository.findById(subscriptionId)
            .orElseThrow(() ->
                    new RuntimeException("Subscription not found with ID: " + subscriptionId));

    subscription.setEndDate(subscription.getEndDate().plusMonths(months));

    subscription.setStatus(SubscriptionStatus.ACTIVE);

    subscriptionRepository.save(subscription);

    Customer customer = subscription.getCustomer();

    return SubscriptionResponse.builder()
            .id(subscription.getId())
            .planName(subscription.getPlanName())
            .startDate(subscription.getStartDate())
            .endDate(subscription.getEndDate())
            .monthlyFee(subscription.getMonthlyFee())
            .autoRenew(subscription.getAutoRenew())
            .status(subscription.getStatus())
            .customerId(customer.getId())
            .customerName(customer.getCustomerName())
            .build();
}
}