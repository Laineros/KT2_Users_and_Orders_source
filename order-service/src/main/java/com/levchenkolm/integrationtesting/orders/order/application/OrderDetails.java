package com.levchenkolm.integrationtesting.orders.order.application;

import com.levchenkolm.integrationtesting.orders.order.domain.Order;

public record OrderDetails(Order order, UserSummary user, long userLookupNanos) {
}
