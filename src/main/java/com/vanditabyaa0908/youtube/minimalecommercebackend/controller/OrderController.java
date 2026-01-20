package com.vanditabyaa0908.youtube.minimalecommercebackend.controller;

import com.vanditabyaa0908.youtube.minimalecommercebackend.dto.CreateOrderRequest;
import com.vanditabyaa0908.youtube.minimalecommercebackend.model.Order;
import com.vanditabyaa0908.youtube.minimalecommercebackend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order create(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request.getUserId());
    }

    @GetMapping("/{orderId}")
    public Order get(@PathVariable String orderId) {
        return orderService.getOrder(orderId);
    }
}