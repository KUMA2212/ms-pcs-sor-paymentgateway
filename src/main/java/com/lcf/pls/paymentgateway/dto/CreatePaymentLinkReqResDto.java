package com.lcf.pls.paymentgateway.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.lcf.pls.paymentgateway.schema.razorpay.request.Customer;
import com.lcf.pls.paymentgateway.schema.razorpay.request.Notify;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.OffsetDateTime;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreatePaymentLinkReqResDto {

    @JsonProperty("amount")
    private Integer amount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("receipt")
    private String receipt;

    @JsonProperty("expireAt")
    private OffsetDateTime expireAt;

    @JsonProperty("referenceId")
    private String referenceId;

    @JsonProperty("transactionType")
    private String transactionType;

    @JsonProperty("callbackUrl")
    private String callbackUrl;

    @JsonProperty("callbackMethod")
    private String callbackMethod;

    @JsonProperty("customer")
    private Customer customer;

    @JsonProperty("notify")
    private Notify notify;

    @JsonProperty("amountPaid")
    private String amountPaid;

    @JsonProperty("createdAt")
    private OffsetDateTime createdAt;

    @JsonProperty("payLinkId")
    private String payLinkId;

    @JsonProperty("status")
    private String status;

    @JsonProperty("paymentUrl")
    private String paymentUrl;

    @JsonProperty("expiryDetails")
    private ExpiryDetails expiryDetails;
}
