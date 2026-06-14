package com.lcf.pls.paymentgateway.facade;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lcf.pls.paymentgateway.common.ApplicationConstants;
import com.lcf.pls.paymentgateway.schema.razorpay.request.*;
import com.lcf.pls.paymentgateway.utils.MasterUtils;
import com.lcf.pls.paymentgateway.utils.RestCallChecker;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@AllArgsConstructor
public class PgManagementFacadeImpl implements PgManagementFacade {
    private RestTemplate restTemplate;

    public PgCustomerRequestResponse getRpCustomer(String url, int connTimeOut, int readTimeOut, String encodedToken) {
        String response = null;
        PgCustomerRequestResponse pgCustomerRequestResponse = null;
        try {

            HttpHeaders headers = new HttpHeaders();
            headers.add(ApplicationConstants.HEADER_ACCEPT, MediaType.APPLICATION_JSON_VALUE);
            headers.add(ApplicationConstants.AUTHORIZATION, encodedToken);

            response = (String) RestCallChecker.callRestGetService(url,
                    MasterUtils.createRequest("getRazorPayCustomerDetails", headers), String.class, restTemplate, connTimeOut, readTimeOut);

            pgCustomerRequestResponse = new ObjectMapper().readValue(response, PgCustomerRequestResponse.class);
            return pgCustomerRequestResponse;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return pgCustomerRequestResponse;
    }

    public PgCustomerRequestResponse createRpCustomer(String url, int connTimeOut, int readTimeOut, String encodedToken, PgCustomerRequestResponse request) {
        String response = null;
        PgCustomerRequestResponse pgCustomerRequestResponse = null;
        try {

            HttpHeaders headers = new HttpHeaders();
            headers.add(ApplicationConstants.HEADER_ACCEPT, MediaType.APPLICATION_JSON_VALUE);
            headers.add(ApplicationConstants.AUTHORIZATION, encodedToken);
            headers.add(ApplicationConstants.SORNAME, ApplicationConstants.SORNAME);

            response = (String) RestCallChecker.callRestPostService(url,
                    MasterUtils.createRequest(request, headers), String.class, restTemplate, connTimeOut, readTimeOut);

            pgCustomerRequestResponse = new ObjectMapper().readValue(response, PgCustomerRequestResponse.class);
            return pgCustomerRequestResponse;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return pgCustomerRequestResponse;
    }

    @Override
    public PgPaymentResponse findPGPaymentById(String url, int connTimeOut, int readTimeOut, String encodedToken) {
        String response = null;
        PgPaymentResponse pgResponse = null;
        try {

            HttpHeaders headers = new HttpHeaders();
            headers.add(ApplicationConstants.HEADER_ACCEPT, MediaType.APPLICATION_JSON_VALUE);
            headers.add(ApplicationConstants.AUTHORIZATION, encodedToken);

            response = (String) RestCallChecker.callRestGetService(url,
                    MasterUtils.createRequest("getRazorPayPaymentDetails", headers), String.class, restTemplate, connTimeOut, readTimeOut);

            pgResponse = new ObjectMapper().readValue(response, PgPaymentResponse.class);
            return pgResponse;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return pgResponse;
    }

    @Override
    public PgPaymentLinkRequestResponse createPgPaymentLink(String url, int connTimeOut, int readTimeOut, String encodedToken, PgPaymentLinkRequestResponse request) {
        String response = null;
        PgPaymentLinkRequestResponse requestResponse = null;
        try {

            HttpHeaders headers = new HttpHeaders();
            headers.add(ApplicationConstants.HEADER_ACCEPT, MediaType.APPLICATION_JSON_VALUE);
            headers.add(ApplicationConstants.AUTHORIZATION, encodedToken);

            response = (String) RestCallChecker.callRestPostService(url,
                    MasterUtils.createRequest(request, headers), String.class, restTemplate, connTimeOut, readTimeOut);

            requestResponse = new ObjectMapper().readValue(response, PgPaymentLinkRequestResponse.class);
            return requestResponse;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return requestResponse;
    }

    @Override
    public PgPaymentLinkRequestResponse findPaymentByPayLinkId(String url, int connTimeOut, int readTimeOut, String encodedToken) {
        String response = null;
        PgPaymentLinkRequestResponse pgResponse = null;
        try {

            HttpHeaders headers = new HttpHeaders();
            headers.add(ApplicationConstants.HEADER_ACCEPT, MediaType.APPLICATION_JSON_VALUE);
            headers.add(ApplicationConstants.AUTHORIZATION, encodedToken);

            response = (String) RestCallChecker.callRestGetService(url,
                    MasterUtils.createRequest("getRazorPayPaymentLinkDetails", headers), String.class, restTemplate, connTimeOut, readTimeOut);

            pgResponse = new ObjectMapper().readValue(response, PgPaymentLinkRequestResponse.class);
            return pgResponse;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return pgResponse;
    }
}
