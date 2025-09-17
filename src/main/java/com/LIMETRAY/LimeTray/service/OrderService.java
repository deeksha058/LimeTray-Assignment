package com.LIMETRAY.LimeTray.service;
import com.LIMETRAY.LimeTray.dto.OrderDTO;
import com.LIMETRAY.LimeTray.dto.OrderStatusUpdateDTO;
import com.LIMETRAY.LimeTray.entity.BookingStatus;
import com.LIMETRAY.LimeTray.entity.OrderEntity;
import com.LIMETRAY.LimeTray.queue.OrderProducer;
import com.LIMETRAY.LimeTray.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    public OrderEntity placeOrder(OrderDTO dto) {
        OrderEntity entity = OrderEntity.builder()
                .customerName(dto.getCustomerName())
                .items(dto.getItems())
                .totalAmount(dto.getTotalAmount())
                .orderTime(LocalDateTime.now())
                .status(BookingStatus.PENDING)
                .build();

        OrderEntity order =  orderRepository.save(entity);
        orderProducer.send(order);
        return order;
    }

    public List<OrderEntity> getAllOrders(int page, int size) {
        return orderRepository.findAll(PageRequest.of(page, size)).getContent();
    }

    public Optional<OrderEntity> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public OrderEntity updateOrderStatus(Long id, OrderStatusUpdateDTO dto) {
        OrderEntity entity = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        entity.setStatus(dto.getStatus());
        return orderRepository.save(entity);
    }
}
