package com.vanditabyaa0908.youtube.minimalecommercebackend.service;

import com.vanditabyaa0908.youtube.minimalecommercebackend.dto.PaymentWebhookRequest;
import com.vanditabyaa0908.youtube.minimalecommercebackend.model.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class MockPaymentClient {

    private final RestTemplate restTemplate;

    public void process(Payment payment) {
        new Thread(() -> {
            try {
                Thread.sleep(3000);
                PaymentWebhookRequest request = new PaymentWebhookRequest();
                request.setOrderId(payment.getOrderId());
                request.setPaymentId(payment.getPaymentId());
                request.setStatus("SUCCESS");
                restTemplate.postForObject(
                        "http://localhost:8080/api/webhooks/payment",
                        request,
                        Void.class
                );
            } catch (Exception ignored) {
            }
        }).start();
    }
}