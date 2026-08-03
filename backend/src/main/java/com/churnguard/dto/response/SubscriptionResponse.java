package com.churnguard.dto.response;

import com.churnguard.enums.SubscriptionStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class SubscriptionResponse {

    private Long id;

    private String planName;

    private LocalDate startDate;

    private LocalDate endDate;

    private Double monthlyFee;

    private Boolean autoRenew;

    private SubscriptionStatus status;

    private Long customerId;

    private String customerName;
}