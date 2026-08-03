package com.churnguard.service;

import com.churnguard.dto.response.RevenueReportResponse;

import java.util.List;
import com.churnguard.dto.response.TopCustomerResponse;

import com.churnguard.dto.response.ExpiringSubscriptionResponse;

import com.churnguard.dto.response.ExpiredSubscriptionResponse;

import com.churnguard.dto.response.SubscriptionStatusReportResponse;


public interface ReportService {

    RevenueReportResponse getRevenueReport();

    List<TopCustomerResponse> getTopCustomers();

    List<ExpiringSubscriptionResponse> getExpiringSubscriptions();

    List<ExpiredSubscriptionResponse> getExpiredSubscriptions();

    SubscriptionStatusReportResponse getSubscriptionStatusReport();

}