package com.k24.bai2.controller;

import com.k24.bai2.model.Order;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public Order createOrder(@RequestBody Order orderRequest) {
        // Sinh orderId tự động bằng UUID
        String generatedId = UUID.randomUUID().toString();

        // Tạo đối tượng Order hoàn chỉnh
        Order newOrder = new Order(
                generatedId,
                orderRequest.getCustomerName(),
                orderRequest.getAddress(),
                orderRequest.getProductId(),
                orderRequest.getQuantity()
        );

        // Thực tế: lưu vào DB, rồi trả về
        return newOrder;
    }
}
