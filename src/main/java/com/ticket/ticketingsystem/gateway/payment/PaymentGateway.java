package com.ticket.ticketingsystem.gateway.payment;

import com.ticket.ticketingsystem.dto.auth.PaymentAdviceRequest;
import com.ticket.ticketingsystem.dto.auth.PaymentAdviceResponse;
import com.ticket.ticketingsystem.dto.payment.VerifyPaymentResponse;

public interface PaymentGateway {
    PaymentAdviceResponse createPaymentAdvice(
            PaymentAdviceRequest request
    );

    VerifyPaymentResponse verifyPayment(String paymentReference);
}
