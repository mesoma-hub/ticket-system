package com.ticket.ticketingsystem.service.payment;

import com.ticket.ticketingsystem.gateway.payment.PaymentGateway;
import com.ticket.ticketingsystem.dto.auth.PaymentAdviceRequest;
import com.ticket.ticketingsystem.dto.auth.PaymentAdviceResponse;
import com.ticket.ticketingsystem.service.interfaces.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentGateway paymentGateway;

    @Override
    public PaymentAdviceResponse createAdvice(PaymentAdviceRequest request) {
        return paymentGateway.createPaymentAdvice(request);
    }

}
