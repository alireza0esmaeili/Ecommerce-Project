package com.zosh.entity;

import com.zosh.enums.PaymentStatus;
import jakarta.persistence.Embeddable;

@Embeddable
public class PaymentDetails {

    private String paymentId;

    private String razorPaymentLinkId;

    private String razorPaymentLinkRefrenceId;

    private String razorPaymentLinkStatus;

    private String razorPaymentIdZWSP;

    private PaymentStatus status;
}
