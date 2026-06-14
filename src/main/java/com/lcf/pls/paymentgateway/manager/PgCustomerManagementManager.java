package com.lcf.pls.paymentgateway.manager;


import com.lcf.pls.paymentgateway.common.ApplicationConstants;
import com.lcf.pls.paymentgateway.common.ValidationHelper;
import com.lcf.pls.paymentgateway.dto.*;
import com.lcf.pls.paymentgateway.config.RazorPayProperties;
import com.lcf.pls.paymentgateway.facade.PgManagementFacade;
import com.lcf.pls.paymentgateway.mapper.PgManagementMapper;
import com.lcf.pls.paymentgateway.schema.razorpay.request.*;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PgCustomerManagementManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(PgCustomerManagementManager.class);

    private PgManagementFacade pgCustomerManagementFacade;
    private RazorPayProperties razorPayProperties;

    public CustomerResponseDto findPGCustomerById(String customerId) {

        String encodedToken = ValidationHelper.validateAndGetEncodedToken(razorPayProperties.getMid(), razorPayProperties.getMidKey());
        String baseUrl = razorPayProperties.getUrl().concat(razorPayProperties.getGetPgCustomerUrl());
        String pgCustomerUrl = PgManagementMapper.createPgUrl(customerId, baseUrl, ApplicationConstants.CUSTOMER_ID);
        PgCustomerRequestResponse pgCustomerRequestResponse = pgCustomerManagementFacade.getRpCustomer(pgCustomerUrl, razorPayProperties.getConnTimeout(), razorPayProperties.getReadTimeout(), encodedToken);

        return PgManagementMapper.setPgCustomerResponse(pgCustomerRequestResponse);
    }

    public CustomerResponseDto createPGCustomer(CreateCustomerRequestDto customerRequest) {
        String encodedToken = ValidationHelper.validateAndGetEncodedToken(razorPayProperties.getMid(), razorPayProperties.getMidKey());
        LOGGER.info("encodedToken ::{}", encodedToken);

        String baseUrl = razorPayProperties.getUrl().concat(razorPayProperties.getCreatePgCustomerUrl());
        PgCustomerRequestResponse request = PgManagementMapper.setPgCustomerRequest(customerRequest);
        System.out.println("request ::" + request);
        PgCustomerRequestResponse response = pgCustomerManagementFacade.createRpCustomer(baseUrl, razorPayProperties.getConnTimeout(), razorPayProperties.getReadTimeout(), encodedToken, request);
        return PgManagementMapper.setPgCustomerResponse(response);
    }



    public PaymentResponseDto findPGPaymentById(String paymentId) {

        String encodedToken = ValidationHelper.validateAndGetEncodedToken(razorPayProperties.getMid(), razorPayProperties.getMidKey());
        String baseUrl = razorPayProperties.getUrl().concat(razorPayProperties.getGetPgPaymentUrl());

        String pgPaymentUrl = PgManagementMapper.createPgUrl(paymentId, baseUrl, ApplicationConstants.PAYMENT_ID);
        PgPaymentResponse pgResponse = pgCustomerManagementFacade.findPGPaymentById(pgPaymentUrl, razorPayProperties.getConnTimeout(), razorPayProperties.getReadTimeout(), encodedToken);

        return PgManagementMapper.setPgPaymentResponse(pgResponse);
    }


    public CreatePaymentLinkReqResDto createPgPaymentLink(CreatePaymentLinkReqResDto paymentRequest) {

        String encodedToken = ValidationHelper.validateAndGetEncodedToken(razorPayProperties.getMid(), razorPayProperties.getMidKey());
        String baseUrl = razorPayProperties.getUrl().concat(razorPayProperties.getCreatePaymentLinkUrl());
        PgPaymentLinkRequestResponse request = PgManagementMapper.setPgPaymentLinkRequest(paymentRequest);
        PgPaymentLinkRequestResponse response = pgCustomerManagementFacade.createPgPaymentLink(baseUrl, razorPayProperties.getConnTimeout(), razorPayProperties.getReadTimeout(), encodedToken, request);
        return PgManagementMapper.setPgPaymentLinkResponse(response);

    }

    public CreatePaymentLinkReqResDto findPaymentByPayLinkId(String payLinkId) {

        String encodedToken = ValidationHelper.validateAndGetEncodedToken(razorPayProperties.getMid(), razorPayProperties.getMidKey());
        String baseUrl = razorPayProperties.getUrl().concat(razorPayProperties.getGetPgPaymentLinkUrl());

        String pgOrderUrl = PgManagementMapper.createPgUrl(payLinkId, baseUrl, ApplicationConstants.PAYMENT_LINK_ID);
        PgPaymentLinkRequestResponse pgResponse = pgCustomerManagementFacade.findPaymentByPayLinkId(pgOrderUrl, razorPayProperties.getConnTimeout(), razorPayProperties.getReadTimeout(), encodedToken);

        return PgManagementMapper.setPgPaymentLinkResponse(pgResponse);
    }
}
