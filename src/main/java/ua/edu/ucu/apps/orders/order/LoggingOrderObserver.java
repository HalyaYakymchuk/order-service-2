package ua.edu.ucu.apps.orders.order;

import java.util.Objects;
import java.util.logging.Logger;

/** Observer that logs every status change of an order without modifying {@link Order}. */
public class LoggingOrderObserver implements OrderObserver {
    private static final Logger LOGGER = Logger.getLogger(LoggingOrderObserver.class.getName());

    @Override
    public void update(Order order, OrderStatus status) {
        Objects.requireNonNull(order, "order must not be null");
        Objects.requireNonNull(status, "status must not be null");
        LOGGER.info(() -> "Order #" + order.getId() + ": " + status);
    }
}
