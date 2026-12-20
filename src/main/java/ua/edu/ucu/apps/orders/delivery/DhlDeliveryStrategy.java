package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.Objects;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers items via DHL and returns a tracking note. */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        Objects.requireNonNull(items, "items must not be null");
        return "DHL: dispatched " + items.size() + " item(s)";
    }
}
