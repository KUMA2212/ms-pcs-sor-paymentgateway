package com.lcf.pls.paymentgateway.service;

import com.lcf.pls.paymentgateway.dto.*;
import com.lcf.pls.paymentgateway.manager.PgCustomerManagementManager;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PgManagementService {
    private PgCustomerManagementManager pgCustomerManagementManager;

    public CustomerResponseDto findPGCustomerById(String customerId) {

        return pgCustomerManagementManager.findPGCustomerById(customerId);
    }

    public CustomerResponseDto createPGCustomer(CreateCustomerRequestDto createCustomerRequest) {

        return pgCustomerManagementManager.createPGCustomer(createCustomerRequest);
    }


    public PaymentResponseDto findPGPaymentById(String paymentId) {

        return pgCustomerManagementManager.findPGPaymentById(paymentId);
    }

    public CreatePaymentLinkReqResDto createPgPaymentLink(CreatePaymentLinkReqResDto request) {

        return pgCustomerManagementManager.createPgPaymentLink(request);
    }

    public CreatePaymentLinkReqResDto findPaymentByPayLinkId(String payLinkId) {

        return pgCustomerManagementManager.findPaymentByPayLinkId(payLinkId);
    }

}
