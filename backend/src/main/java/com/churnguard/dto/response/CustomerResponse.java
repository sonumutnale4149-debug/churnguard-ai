package com.churnguard.dto.response;

import com.churnguard.enums.CustomerStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class CustomerResponse {

    private Long id;

    private String customerName;

    private String email;

    private String phoneNumber;

    private String companyName;

    private String subscriptionPlan;

    private Double monthlyFee;

    private LocalDate joinDate;

    private CustomerStatus status;
}