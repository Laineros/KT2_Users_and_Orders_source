package com.levchenkolm.integrationtesting.orders.order.application;

import com.levchenkolm.integrationtesting.orders.order.domain.Order;
import com.levchenkolm.integrationtesting.orders.order.domain.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class OrderService {
    private final OrderRepository orders;
    private final UserDirectory users;

    public OrderService(OrderRepository orders, UserDirectory users) {
        this.orders = orders;
        this.users = users;
    }

    public OrderDetails create(UUID userId, String product, int quantity, BigDecimal unitPrice) {
        long start = System.nanoTime();
        var user = users.getById(userId);
        long userLookupNanos = System.nanoTime() - start;
        var order = new Order(UUID.randomUUID(), userId, product.strip(), quantity, unitPrice);
        orders.save(order);
        return new OrderDetails(order, user, userLookupNanos);
    }

    public OrderDetails getById(UUID id) {
        var order = orders.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
        long start = System.nanoTime();
        var user = users.getById(order.userId());
        return new OrderDetails(order, user, System.nanoTime() - start);
    }
}
