package com.vanditabyaa0908.youtube.minimalecommercebackend.controller;

import com.vanditabyaa0908.youtube.minimalecommercebackend.dto.PaymentRequest;
import com.vanditabyaa0908.youtube.minimalecommercebackend.model.Payment;
import com.vanditabyaa0908.youtube.minimalecommercebackend.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create")
    public Payment create(@RequestBody PaymentRequest request) {
        return paymentService.create(request);
    }
}