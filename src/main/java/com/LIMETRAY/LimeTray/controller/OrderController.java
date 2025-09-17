package com.LIMETRAY.LimeTray.controller;
import com.LIMETRAY.LimeTray.dto.OrderDTO;
import com.LIMETRAY.LimeTray.dto.OrderStatusUpdateDTO;
import com.LIMETRAY.LimeTray.entity.BookingStatus;
import com.LIMETRAY.LimeTray.entity.OrderEntity;
import com.LIMETRAY.LimeTray.exception.OrderNotFoundException;
import com.LIMETRAY.LimeTray.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderEntity placeOrder(@Valid @RequestBody OrderDTO dto) {
        return orderService.placeOrder(dto);
    }

    @GetMapping
    public List<OrderEntity> getAllOrders(@RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        return orderService.getAllOrders(page, size);
    }

    @GetMapping("/{id}/status")
    public BookingStatus getOrderStatus(@PathVariable Long id) {
        return orderService.getOrderById(id)
                .map(OrderEntity::getStatus)
                .orElseThrow(() -> new OrderNotFoundException("Order not found"));
    }

    @PutMapping("/{id}/status")
    public OrderEntity updateStatus(@PathVariable Long id,
                                    @Valid @RequestBody OrderStatusUpdateDTO dto) {
        return orderService.updateOrderStatus(id, dto);
    }
}
