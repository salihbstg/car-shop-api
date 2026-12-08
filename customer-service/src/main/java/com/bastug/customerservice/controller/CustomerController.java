package com.bastug.customerservice.controller;

import com.bastug.customerservice.dtos.CreateCustomerRequest;
import com.bastug.customerservice.dtos.CustomerResponse;
import com.bastug.customerservice.dtos.CustomerUpdateRequest;
import com.bastug.customerservice.service.CustomerService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @SecurityRequirement(name = "bearerToken")
    ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CreateCustomerRequest createCustomerRequest) {
        return ResponseEntity.ok(customerService.createCustomer(createCustomerRequest));
    }

    @GetMapping
    @SecurityRequirement(name = "bearerToken")
    ResponseEntity<Page<CustomerResponse>> getCustomers(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(customerService.getCustomers(pageable));
    }
    @GetMapping("{id}")
    @SecurityRequirement(name = "bearerToken")
    ResponseEntity<CustomerResponse> getCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomer(id));
    }

    @GetMapping("/by-email")
    @SecurityRequirement(name = "bearerToken")
    ResponseEntity<CustomerResponse> getCustomerByEmail(@RequestParam String email) {
        return ResponseEntity.ok(customerService.getCustomerByEmail(email));
    }

    @GetMapping("/by-phone")
    @SecurityRequirement(name = "bearerToken")
    ResponseEntity<Boolean> existsByPhone(@RequestParam String phone){
        return ResponseEntity.ok(customerService.existsByPhone(phone));
    }

    @SecurityRequirement(name = "bearerToken")
    @PatchMapping("{id}")
    ResponseEntity<CustomerResponse> updateCustomer(@Valid @RequestBody CustomerUpdateRequest customerUpdateRequest, @PathVariable Long id){
        return ResponseEntity.ok(customerService.updateCustomer(customerUpdateRequest,id));
    }

    @SecurityRequirement(name = "bearerToken")
    @DeleteMapping("{id}")
    ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
    @SecurityRequirement(name = "bearerToken")
    @GetMapping("/me")
    ResponseEntity<CustomerResponse> getCustomerByToken(@RequestHeader("Authorization") String token){
        return ResponseEntity.ok(customerService.findWithToken(token.substring(7)));
    }

}
