package com.lcf.pls.paymentgateway.facade;

import com.lcf.pls.paymentgateway.schema.razorpay.request.*;

public interface PgManagementFacade {

    PgCustomerRequestResponse getRpCustomer(String url, int connTimeOut, int readTimeOut, String encodedToken);

    PgCustomerRequestResponse createRpCustomer(String url, int connTimeOut, int readTimeOut, String encodedToken, PgCustomerRequestResponse request);

    PgPaymentResponse findPGPaymentById(String url, int connTimeOut, int readTimeOut, String encodedToken);

    PgPaymentLinkRequestResponse createPgPaymentLink(String url, int connTimeOut, int readTimeOut, String encodedToken, PgPaymentLinkRequestResponse request);

    PgPaymentLinkRequestResponse findPaymentByPayLinkId(String url, int connTimeOut, int readTimeOut, String encodedToken);

}