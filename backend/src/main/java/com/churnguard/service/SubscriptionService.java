package com.churnguard.service;

import com.churnguard.dto.request.SubscriptionRequest;
import com.churnguard.dto.response.SubscriptionResponse;
import java.util.List;

public interface SubscriptionService {

    SubscriptionResponse createSubscription(SubscriptionRequest request);
    List<SubscriptionResponse> getAllSubscriptions();
    SubscriptionResponse getSubscriptionById(Long id);
    SubscriptionResponse updateSubscription(Long id, SubscriptionRequest request);
    void deleteSubscription(Long id);
    List<SubscriptionResponse> getSubscriptionsByCustomer(Long customerId);
    SubscriptionResponse renewSubscription(Long subscriptionId, int months);

}