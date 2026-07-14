package com.ticket.ticketingsystem.service.interfaces.payment;

import com.ticket.ticketingsystem.dto.auth.PaymentAdviceRequest;
import com.ticket.ticketingsystem.dto.auth.PaymentAdviceResponse;

public interface PaymentService {
    PaymentAdviceResponse createAdvice(
            PaymentAdviceRequest request
    );
}
