package com.ticket.ticketingsystem.mappers;

import com.ticket.ticketingsystem.dto.auth.CustomerRequest;
import com.ticket.ticketingsystem.dto.auth.PaymentAdviceRequest;
import com.ticket.ticketingsystem.entity.payment.PaymentChannel;
import com.ticket.ticketingsystem.entity.payment.Transaction;
import com.ticket.ticketingsystem.entity.ticket.Event;
import com.ticket.ticketingsystem.entity.ticket.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.Arrays;
import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        imports = List.class
)
public interface PaymentAdviceMapper {
    @Mapping(target = "amount", source = "transaction.amount")
    @Mapping(target = "currency", constant = "NGN")
    @Mapping(target = "merchantRef", source = "transaction.merchantReference")
    @Mapping(target = "narration", source = "event.title")
    @Mapping(target = "shouldTokenizeCard", constant = "false")
    @Mapping(target = "splitCode", constant = "")
    @Mapping(target = "mcc", constant = "0")
    @Mapping(target = "merchantDescriptor", constant = "Ticketing System")
    @Mapping(target = "channels", expression = "java(paymentChannels())")
    @Mapping(target = "customer", source = "user")

    @Mapping(target = "integrationKey", source = "integrationKey")
    @Mapping(target = "callBackUrl", source = "callbackUrl")
    @Mapping(target = "notificationUrl", source = "notificationUrl")

    PaymentAdviceRequest toRequest(
            Transaction transaction,
            User user,
            Event event,
            String integrationKey,
            String callbackUrl,
            String notificationUrl);

    @Mapping(target = "customerId", expression = "java(user.getId().toString())")
    @Mapping(target = "customerLastName", source = "lastName")
    @Mapping(target = "customerFirstName", source = "firstName")
    @Mapping(target = "customerEmail", source = "email")
    @Mapping(target = "customerPhoneNumber", source = "phone")
    @Mapping(target = "customerAddress", constant = "")
    @Mapping(target = "customerCity", constant = "")
    @Mapping(target = "customerStateCode", constant = "")
    @Mapping(target = "customerPostalCode", constant = "")
    @Mapping(target = "customerCountryCode", constant = "NG")
    CustomerRequest toCustomer(User user);

    default List<String> paymentChannels() {
        return Arrays.stream(PaymentChannel.values())
                .map(PaymentChannel::getValue)
                .toList();
    }
}
