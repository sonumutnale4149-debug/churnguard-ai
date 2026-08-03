package com.churnguard.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionStatusReportResponse {

    private long active;

    private long expired;

    private long cancelled;
}