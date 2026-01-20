package com.vanditabyaa0908.youtube.minimalecommercebackend.repository;

import com.vanditabyaa0908.youtube.minimalecommercebackend.model.OrderItem;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderItemRepository extends MongoRepository<OrderItem, String> {
    List<OrderItem> findByOrderId(String orderId);
}
