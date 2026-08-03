package com.churnguard.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

    private long totalCustomers;

    private long activeCustomers;

    private long inactiveCustomers;

    private double totalRevenue;

    private long activeSubscriptions;

    private long expiredSubscriptions;

    private long expiringSoon;

    private long autoRenewEnabled;

    private long autoRenewDisabled;
}