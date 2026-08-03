package com.churnguard.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RevenueReportResponse {

    private Double totalRevenue;

    private Long activeSubscriptions;

    private Double averageRevenuePerSubscription;

}