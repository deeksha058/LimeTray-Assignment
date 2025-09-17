package com.LIMETRAY.LimeTray.queue;
import com.LIMETRAY.LimeTray.entity.OrderEntity;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
@Getter
public class OrderProducer {

    private final BlockingQueue<OrderEntity> queue = new LinkedBlockingQueue<>();

    public void send(OrderEntity order) {
        queue.offer(order);
    }
}
