package com.ticket.ticketingsystem.service.ticket;

import com.ticket.ticketingsystem.config.PelPayProperties;
import com.ticket.ticketingsystem.dto.auth.PaymentAdviceRequest;
import com.ticket.ticketingsystem.dto.auth.PaymentAdviceResponse;
import com.ticket.ticketingsystem.dto.ticket.CreateOrderRequest;
import com.ticket.ticketingsystem.dto.ticket.CreateOrderResponse;
import com.ticket.ticketingsystem.entity.payment.Transaction;
import com.ticket.ticketingsystem.entity.payment.TransactionStatus;
import com.ticket.ticketingsystem.entity.ticket.Event;
import com.ticket.ticketingsystem.entity.ticket.Order;
import com.ticket.ticketingsystem.entity.ticket.OrderStatus;
import com.ticket.ticketingsystem.entity.ticket.User;
import com.ticket.ticketingsystem.exception.PaymentException;
import com.ticket.ticketingsystem.mappers.PaymentAdviceMapper;
import com.ticket.ticketingsystem.repository.EventRepository;
import com.ticket.ticketingsystem.repository.OrderRepository;
import com.ticket.ticketingsystem.repository.TransactionRepository;
import com.ticket.ticketingsystem.repository.UserRepository;
import com.ticket.ticketingsystem.service.interfaces.payment.PaymentService;
import com.ticket.ticketingsystem.service.interfaces.ticket.OrderService;
import com.ticket.ticketingsystem.util.ReferenceGenerator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private static final UUID USER_ID = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

    private final OrderRepository orderRepository;

    private final EventRepository eventRepository;

    private final UserRepository userRepository;

    private final TransactionRepository transactionRepository;

    private final PaymentService paymentService;

    private final PaymentAdviceMapper paymentAdviceMapper;

    private final ReferenceGenerator referenceGenerator;

    private final PelPayProperties pelPayProperties;

    @Override
    public CreateOrderResponse createOrder(CreateOrderRequest request) {
        // Create the event look up
        Event event = eventRepository.findById(request.eventId())
                .orElseThrow(() -> new IllegalArgumentException("Event not found")); // replace with EventNotFoundException later

        // validate the capacity
        long remaining = event.getCapacity() - event.getTicketsSold();
        if (request.quantity() > remaining) {
            throw new IllegalArgumentException("Not enough tickets available");
        }

        User user = userRepository.findById(USER_ID).orElseThrow();

        // Next we calculate payment totals
        BigDecimal total = event.getPrice().multiply(BigDecimal.valueOf(request.quantity()));


        Order order = Order.builder()
                .orderReference(referenceGenerator.generateOrderReference())
                .event(event)
                .user(user)
                .amount(total)
                .quantity(request.quantity())
                .status(OrderStatus.PENDING)
                .build();

        orderRepository.save(order);

        // create transaction
        Transaction newTransaction = Transaction.builder()
                .merchantReference(referenceGenerator.generateMerchantReference())
                .amount(total)
                .currency(pelPayProperties.currency())
                .customerEmail(user.getEmail())
                .customerName(user.getFirstName() + " " + user.getLastName())
                .customerPhone(user.getPhone())
                .order(order)
                .status(TransactionStatus.PENDING)
                .build();

        transactionRepository.save(newTransaction);

        // Build Advice Request
        PaymentAdviceRequest adviceRequest = paymentAdviceMapper.toRequest(
                newTransaction,
                user,
                event,
                pelPayProperties.integrationKey(),
                pelPayProperties.callbackUrl(),
                pelPayProperties.notificationUrl()
        );

        // Call PelPay
        PaymentAdviceResponse adviceResponse = paymentService.createAdvice(adviceRequest);

        if (!adviceResponse.requestSuccessful()) {

            newTransaction.setStatus(TransactionStatus.FAILED);

            throw new PaymentException("Unable to create payment advice.");

        }
        // Now PelPay gives us: Advice Reference, Payment URL and Status
        // Next we update transaction
        newTransaction.setAdviceReference(adviceResponse.responseData().adviceReference());
        newTransaction.setStatus(TransactionStatus.PROCESSING);

        // Within a transaction, after the first save the entity is managed by JPA.
        // That means you can simply do: newTransaction.setAdviceReference(...);
        // newTransaction.setStatus(TransactionStatus.PROCESSING);
        // we don't need to save again since it's managed by hibernate already
        //transactionRepository.save(newTransaction);

        return new CreateOrderResponse(
                order.getOrderReference(),
                newTransaction.getMerchantReference(),
                adviceResponse.responseData().paymentUrl()
        );
    }
}
