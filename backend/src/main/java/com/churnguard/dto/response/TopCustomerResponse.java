package com.churnguard.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TopCustomerResponse {

    private Long customerId;

    private String customerName;

    private String companyName;

    private Double monthlyFee;
}