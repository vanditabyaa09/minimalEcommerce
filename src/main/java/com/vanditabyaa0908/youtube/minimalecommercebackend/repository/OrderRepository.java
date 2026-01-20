package com.vanditabyaa0908.youtube.minimalecommercebackend.repository;

import com.vanditabyaa0908.youtube.minimalecommercebackend.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> findByUserId(String userId);
}