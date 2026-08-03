package com.churnguard.service.impl;

import com.churnguard.dto.request.CustomerRequest;
import com.churnguard.dto.response.CustomerResponse;
import com.churnguard.entity.Customer;
import com.churnguard.enums.CustomerStatus;
import com.churnguard.repository.CustomerRepository;
import com.churnguard.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import com.churnguard.exception.CustomerAlreadyExistsException;
import com.churnguard.exception.CustomerNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import org.springframework.data.domain.Sort;


@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
public CustomerResponse addCustomer(CustomerRequest request) {

    if (customerRepository.existsByEmail(request.getEmail())) {
        throw new CustomerAlreadyExistsException(
                "Customer already exists with email: " + request.getEmail());
    }

    Customer customer = Customer.builder()
            .customerName(request.getCustomerName())
            .email(request.getEmail())
            .phoneNumber(request.getPhoneNumber())
            .companyName(request.getCompanyName())
            .subscriptionPlan(request.getSubscriptionPlan())
            .monthlyFee(request.getMonthlyFee())
            .status(CustomerStatus.ACTIVE)
            .build();

    Customer savedCustomer = customerRepository.save(customer);

    return CustomerResponse.builder()
            .id(savedCustomer.getId())
            .customerName(savedCustomer.getCustomerName())
            .email(savedCustomer.getEmail())
            .phoneNumber(savedCustomer.getPhoneNumber())
            .companyName(savedCustomer.getCompanyName())
            .subscriptionPlan(savedCustomer.getSubscriptionPlan())
            .monthlyFee(savedCustomer.getMonthlyFee())
            .joinDate(savedCustomer.getJoinDate())
            .status(savedCustomer.getStatus())
            .build();
}

    @Override
public List<CustomerResponse> getAllCustomers() {

    return customerRepository.findAll()
            .stream()
            .map(customer -> CustomerResponse.builder()
                    .id(customer.getId())
                    .customerName(customer.getCustomerName())
                    .email(customer.getEmail())
                    .phoneNumber(customer.getPhoneNumber())
                    .companyName(customer.getCompanyName())
                    .subscriptionPlan(customer.getSubscriptionPlan())
                    .monthlyFee(customer.getMonthlyFee())
                    .joinDate(customer.getJoinDate())
                    .status(customer.getStatus())
                    .build())
            .toList();
}

    @Override
public CustomerResponse getCustomerById(Long id) {

    Customer customer = customerRepository.findById(id)
            .orElseThrow(() ->
        new CustomerNotFoundException(
                "Customer not found with ID: " + id));

    return CustomerResponse.builder()
            .id(customer.getId())
            .customerName(customer.getCustomerName())
            .email(customer.getEmail())
            .phoneNumber(customer.getPhoneNumber())
            .companyName(customer.getCompanyName())
            .subscriptionPlan(customer.getSubscriptionPlan())
            .monthlyFee(customer.getMonthlyFee())
            .joinDate(customer.getJoinDate())
            .status(customer.getStatus())
            .build();
}

    @Override
public CustomerResponse updateCustomer(Long id, CustomerRequest request) {

    Customer customer = customerRepository.findById(id)
            .orElseThrow(() ->
        new CustomerNotFoundException(
                "Customer not found with ID: " + id));

    customer.setCustomerName(request.getCustomerName());
    customer.setEmail(request.getEmail());
    customer.setPhoneNumber(request.getPhoneNumber());
    customer.setCompanyName(request.getCompanyName());
    customer.setSubscriptionPlan(request.getSubscriptionPlan());
    customer.setMonthlyFee(request.getMonthlyFee());

    Customer updatedCustomer = customerRepository.save(customer);

    return CustomerResponse.builder()
            .id(updatedCustomer.getId())
            .customerName(updatedCustomer.getCustomerName())
            .email(updatedCustomer.getEmail())
            .phoneNumber(updatedCustomer.getPhoneNumber())
            .companyName(updatedCustomer.getCompanyName())
            .subscriptionPlan(updatedCustomer.getSubscriptionPlan())
            .monthlyFee(updatedCustomer.getMonthlyFee())
            .joinDate(updatedCustomer.getJoinDate())
            .status(updatedCustomer.getStatus())
            .build();
}

   @Override
public void deleteCustomer(Long id) {

    Customer customer = customerRepository.findById(id)
            .orElseThrow(() ->
        new CustomerNotFoundException(
                "Customer not found with ID: " + id));

    customerRepository.delete(customer);
}

@Override
public List<CustomerResponse> searchByName(String name) {

    List<Customer> customers =
            customerRepository.findByCustomerNameContainingIgnoreCase(name);

    return customers.stream()
            .map(customer -> CustomerResponse.builder()
                    .id(customer.getId())
                    .customerName(customer.getCustomerName())
                    .email(customer.getEmail())
                    .phoneNumber(customer.getPhoneNumber())
                    .companyName(customer.getCompanyName())
                    .subscriptionPlan(customer.getSubscriptionPlan())
                    .monthlyFee(customer.getMonthlyFee())
                    .joinDate(customer.getJoinDate())
                    .status(customer.getStatus())
                    .build())
            .toList();
}

@Override
public CustomerResponse searchByEmail(String email) {

    Customer customer = customerRepository.findByEmail(email)
            .orElseThrow(() ->
                    new CustomerNotFoundException(
                            "Customer not found with email: " + email));

    return CustomerResponse.builder()
            .id(customer.getId())
            .customerName(customer.getCustomerName())
            .email(customer.getEmail())
            .phoneNumber(customer.getPhoneNumber())
            .companyName(customer.getCompanyName())
            .subscriptionPlan(customer.getSubscriptionPlan())
            .monthlyFee(customer.getMonthlyFee())
            .joinDate(customer.getJoinDate())
            .status(customer.getStatus())
            .build();
}

@Override
public Page<CustomerResponse> getCustomers(int page, int size) {

    return customerRepository.findAll(PageRequest.of(page, size))
            .map(customer -> CustomerResponse.builder()
                    .id(customer.getId())
                    .customerName(customer.getCustomerName())
                    .email(customer.getEmail())
                    .phoneNumber(customer.getPhoneNumber())
                    .companyName(customer.getCompanyName())
                    .subscriptionPlan(customer.getSubscriptionPlan())
                    .monthlyFee(customer.getMonthlyFee())
                    .joinDate(customer.getJoinDate())
                    .status(customer.getStatus())
                    .build());
}

@Override
public List<CustomerResponse> getCustomersSorted(String sortBy) {

    return customerRepository.findAll(Sort.by(sortBy))
            .stream()
            .map(customer -> CustomerResponse.builder()
                    .id(customer.getId())
                    .customerName(customer.getCustomerName())
                    .email(customer.getEmail())
                    .phoneNumber(customer.getPhoneNumber())
                    .companyName(customer.getCompanyName())
                    .subscriptionPlan(customer.getSubscriptionPlan())
                    .monthlyFee(customer.getMonthlyFee())
                    .joinDate(customer.getJoinDate())
                    .status(customer.getStatus())
                    .build())
            .toList();
}

@Override
public Page<CustomerResponse> getCustomers(
        int page,
        int size,
        String sortBy,
        String direction) {

    Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();

    PageRequest pageRequest = PageRequest.of(page, size, sort);

    return customerRepository.findAll(pageRequest)
            .map(customer -> CustomerResponse.builder()
                    .id(customer.getId())
                    .customerName(customer.getCustomerName())
                    .email(customer.getEmail())
                    .phoneNumber(customer.getPhoneNumber())
                    .companyName(customer.getCompanyName())
                    .subscriptionPlan(customer.getSubscriptionPlan())
                    .monthlyFee(customer.getMonthlyFee())
                    .joinDate(customer.getJoinDate())
                    .status(customer.getStatus())
                    .build());
}
}