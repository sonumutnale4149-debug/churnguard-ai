package com.churnguard.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExpiringSubscriptionResponse {

    private Long subscriptionId;

    private String customerName;

    private String planName;

    private LocalDate endDate;

    private long daysRemaining;
}