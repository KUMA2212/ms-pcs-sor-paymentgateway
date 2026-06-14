package com.lcf.pls.paymentgateway.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateCustomerRequestDto {

    @JsonProperty("emailId")
    private String emailId;

    @JsonProperty("customerName")
    private String customerName;

    @JsonProperty("mobileNo")
    private String mobileNo;

}
