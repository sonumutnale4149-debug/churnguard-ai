package com.churnguard.controller;

import com.churnguard.dto.request.CustomerRequest;
import com.churnguard.dto.response.CustomerResponse;
import com.churnguard.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> addCustomer(
            @Valid @RequestBody CustomerRequest request) {

        return ResponseEntity.ok(customerService.addCustomer(request));
    }

    @GetMapping
public ResponseEntity<List<CustomerResponse>> getAllCustomers() {

    return ResponseEntity.ok(customerService.getAllCustomers());
}

@GetMapping("/{id}")
public ResponseEntity<CustomerResponse> getCustomerById(
        @PathVariable Long id) {

    return ResponseEntity.ok(customerService.getCustomerById(id));
}

@PutMapping("/{id}")
public ResponseEntity<CustomerResponse> updateCustomer(
        @PathVariable Long id,
        @Valid @RequestBody CustomerRequest request) {

    return ResponseEntity.ok(customerService.updateCustomer(id, request));
}

@DeleteMapping("/{id}")
public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {

    customerService.deleteCustomer(id);

    return ResponseEntity.ok("Customer deleted successfully.");
}

@GetMapping("/search/name")
public ResponseEntity<List<CustomerResponse>> searchByName(
        @RequestParam String name) {

    return ResponseEntity.ok(customerService.searchByName(name));
}

@GetMapping("/search/email")
public ResponseEntity<CustomerResponse> searchByEmail(
        @RequestParam String email) {

    return ResponseEntity.ok(customerService.searchByEmail(email));
}

@GetMapping("/page")
public ResponseEntity<Page<CustomerResponse>> getCustomers(

        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    return ResponseEntity.ok(customerService.getCustomers(page, size));
}

@GetMapping("/sort")
public ResponseEntity<List<CustomerResponse>> getCustomersSorted(

        @RequestParam(defaultValue = "customerName") String sortBy) {

    return ResponseEntity.ok(customerService.getCustomersSorted(sortBy));
}

@GetMapping("/page-sort")
public ResponseEntity<Page<CustomerResponse>> getCustomers(

        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "customerName") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    return ResponseEntity.ok(
            customerService.getCustomers(
                    page,
                    size,
                    sortBy,
                    direction));
}
}