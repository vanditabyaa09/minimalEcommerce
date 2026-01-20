package com.vanditabyaa0908.youtube.minimalecommercebackend.repository;

import com.vanditabyaa0908.youtube.minimalecommercebackend.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PaymentRepository extends MongoRepository<Payment, String> {
    Optional<Payment> findByOrderId(String orderId);
}
