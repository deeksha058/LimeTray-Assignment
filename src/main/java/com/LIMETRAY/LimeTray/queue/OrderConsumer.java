package com.LIMETRAY.LimeTray.queue;
import com.LIMETRAY.LimeTray.entity.BookingStatus;
import com.LIMETRAY.LimeTray.entity.OrderEntity;
import com.LIMETRAY.LimeTray.repository.OrderRepository;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer implements Runnable {

    private final OrderProducer orderProducer;
    private final OrderRepository orderRepository;

    public OrderConsumer(OrderProducer orderProducer, OrderRepository orderRepository) {
        this.orderProducer = orderProducer;
        this.orderRepository = orderRepository;

        // Start background thread
        new Thread(this).start();
    }

    @Override
    public void run() {
        while (true) {
            try {
                // Take next order from queue (waits if empty)
                OrderEntity order = orderProducer.getQueue().take();

                Thread.sleep(2000);
                order.setStatus(BookingStatus.PROCESSED);
                orderRepository.save(order);

                System.out.println("Processed order: " + order.getId());

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}

