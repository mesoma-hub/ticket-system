package com.ticket.ticketingsystem.service.interfaces.ticket;

import com.ticket.ticketingsystem.dto.ticket.CreateOrderRequest;
import com.ticket.ticketingsystem.dto.ticket.CreateOrderResponse;

public interface OrderService {
    CreateOrderResponse createOrder(CreateOrderRequest request);
}
