package org.sid.rentalcars.rentalcars.services;


import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class PaymentService {

    private final WebClient webClient;

    public PaymentService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api.sandbox.paypal.com/v1/payments/payment").build();
    }

    // Simpler method for handling payment creation (integration with PayPal API)
    public String createPayment(String paymentDetails) {
        return webClient.post()
                .bodyValue(paymentDetails)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}

