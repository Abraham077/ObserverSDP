package coffee;

import java.time.Instant;
import java.util.Objects;

/**
 * Неизменяемый класс, представляющий событие, связанное с заказом кофе.
 */
public final class CoffeeEvent {
    public enum Status { RECEIVED, PREPARING, READY, DELIVERED, CANCELLED }

    private final String orderId;
    private final String coffeeType;
    private final Status status;
    private final Instant timestamp;

    public CoffeeEvent(String orderId, String coffeeType, Status status, Instant timestamp) {
        this.orderId = Objects.requireNonNull(orderId);
        this.coffeeType = Objects.requireNonNull(coffeeType);
        this.status = Objects.requireNonNull(status);
        this.timestamp = Objects.requireNonNull(timestamp);
    }

    public String getOrderId() { return orderId; }
    public String getCoffeeType() { return coffeeType; }
    public Status getStatus() { return status; }
    public Instant getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "CoffeeEvent{" +
                "orderId='" + orderId + '\'' +
                ", coffeeType='" + coffeeType + '\'' +
                ", status=" + status +
                ", timestamp=" + timestamp +
                '}';
    }
}
