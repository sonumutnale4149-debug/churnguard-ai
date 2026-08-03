package com.churnguard.dto.request;

import com.churnguard.enums.SubscriptionStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class SubscriptionRequest {

    @NotBlank(message = "Plan name is required")
    private String planName;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @NotNull(message = "Monthly fee is required")
    private Double monthlyFee;

    @NotNull(message = "Auto renew is required")
    private Boolean autoRenew;

    @NotNull(message = "Status is required")
    private SubscriptionStatus status;

    @NotNull(message = "Customer ID is required")
    private Long customerId;
}