package com.ticket.ticketingsystem.gateway.payment;

import com.ticket.ticketingsystem.dto.auth.PaymentAdviceRequest;
import com.ticket.ticketingsystem.dto.auth.PaymentAdviceResponse;
import com.ticket.ticketingsystem.dto.payment.VerifyPaymentResponse;
import com.ticket.ticketingsystem.exception.PaymentGatewayException;
import com.ticket.ticketingsystem.exception.PelPayErrorResponse;
import com.ticket.ticketingsystem.service.interfaces.auth.AuthenticationService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import tools.jackson.databind.ObjectMapper;

import java.util.function.Consumer;

@Component
@AllArgsConstructor
public class PelPayPaymentGateway implements PaymentGateway {

    private final RestClient pelPayRestClient;
    private final AuthenticationService authenticationService;
    private final ObjectMapper objectMapper;

    @Override
    public PaymentAdviceResponse createPaymentAdvice(PaymentAdviceRequest request) {

        try {
            System.out.println("request: " + request.toString());
            return pelPayRestClient
                    .post()
                    .uri("/payment/advice")
                    .contentType(MediaType.APPLICATION_JSON)
                    .headers(this::addAuthorization)
                    .body(request)
                    .retrieve()
                    .body(PaymentAdviceResponse.class);

        }
        catch (HttpStatusCodeException ex) {
            PelPayErrorResponse errorResponse = objectMapper.readValue(ex.getResponseBodyAsString(), PelPayErrorResponse.class);

            throw new PaymentGatewayException(
                    errorResponse.message() + " (Code: " + errorResponse.responseCode() + ")",
                    ex
            );

        }
        catch (RestClientException ex) {
            throw new PaymentGatewayException("Unable to create payment advice.", ex);
        }
    }

    @Override
    public VerifyPaymentResponse verifyPayment(String paymentReference) {
        try {
            return pelPayRestClient
                    .get()
                    .uri("/api/Transaction/bypaymentreference/{paymentReference}", paymentReference)
                    .headers(this::addAuthorization)
                    .retrieve()
                    .body(VerifyPaymentResponse.class);
        } catch (RestClientException ex) {
            throw new PaymentGatewayException("Unable to verify payment", ex);
        }
    }

    private void addAuthorization(HttpHeaders headers) {
        headers.setBearerAuth(authenticationService.getAccessToken());
    }
}
