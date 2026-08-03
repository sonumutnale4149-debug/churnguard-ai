package com.churnguard.service;

import com.churnguard.dto.request.CustomerRequest;
import com.churnguard.dto.response.CustomerResponse;

import java.util.List;
import org.springframework.data.domain.Page;

public interface CustomerService {

    CustomerResponse addCustomer(CustomerRequest request);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse getCustomerById(Long id);

    CustomerResponse updateCustomer(Long id, CustomerRequest request);

    void deleteCustomer(Long id);

    List<CustomerResponse> searchByName(String name);

CustomerResponse searchByEmail(String email);

Page<CustomerResponse> getCustomers(int page, int size);

List<CustomerResponse> getCustomersSorted(String sortBy);

Page<CustomerResponse> getCustomers(
        int page,
        int size,
        String sortBy,
        String direction);

}