package com.churnguard.controller;

import com.churnguard.dto.request.SubscriptionRequest;
import com.churnguard.dto.response.SubscriptionResponse;
import com.churnguard.service.SubscriptionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.churnguard.dto.response.MessageResponse;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping
    public ResponseEntity<SubscriptionResponse> createSubscription(
            @Valid @RequestBody SubscriptionRequest request) {

        return ResponseEntity.ok(
                subscriptionService.createSubscription(request));
    }

    @GetMapping
public ResponseEntity<List<SubscriptionResponse>> getAllSubscriptions() {

    return ResponseEntity.ok(
            subscriptionService.getAllSubscriptions());
}

@GetMapping("/{id}")
public ResponseEntity<SubscriptionResponse> getSubscriptionById(
        @PathVariable Long id) {

    return ResponseEntity.ok(
            subscriptionService.getSubscriptionById(id));
}

@PutMapping("/{id}")
public ResponseEntity<SubscriptionResponse> updateSubscription(
        @PathVariable Long id,
        @Valid @RequestBody SubscriptionRequest request) {

    return ResponseEntity.ok(
            subscriptionService.updateSubscription(id, request));
}

@DeleteMapping("/{id}")
public ResponseEntity<MessageResponse> deleteSubscription(
        @PathVariable Long id) {

    subscriptionService.deleteSubscription(id);

    return ResponseEntity.ok(
            new MessageResponse("Subscription deleted successfully."));
}

@GetMapping("/customer/{customerId}")
public ResponseEntity<List<SubscriptionResponse>> getSubscriptionsByCustomer(
        @PathVariable Long customerId) {

    return ResponseEntity.ok(
            subscriptionService.getSubscriptionsByCustomer(customerId));
}

@PutMapping("/{id}/renew")
public ResponseEntity<SubscriptionResponse> renewSubscription(
        @PathVariable Long id,
        @RequestParam int months) {

    return ResponseEntity.ok(
            subscriptionService.renewSubscription(id, months));
}
}