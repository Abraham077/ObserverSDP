package coffee;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Класс CoffeeMachine — наблюдаемый субъект (Subject).
 * Он уведомляет всех подписчиков о статусе заказов кофе.
 */
public class CoffeeMachine implements Subject {

    private final List<Observer> observers = new ArrayList<>();

    @Override
    public synchronized void registerObserver(Observer observer) {
        if (observer == null) throw new IllegalArgumentException("Observer cannot be null");
        if (!observers.contains(observer)) observers.add(observer);
    }

    @Override
    public synchronized void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(CoffeeEvent event) {
        List<Observer> snapshot;
        synchronized (this) {
            snapshot = Collections.unmodifiableList(new ArrayList<>(observers));
        }
        for (Observer o : snapshot) {
            try {
                o.update(event);
            } catch (Exception e) {
                System.err.println("Error notifying " + o.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }

    public void createOrder(String orderId, String coffeeType) {
        notifyObservers(new CoffeeEvent(orderId, coffeeType, CoffeeEvent.Status.RECEIVED, Instant.now()));
        notifyObservers(new CoffeeEvent(orderId, coffeeType, CoffeeEvent.Status.PREPARING, Instant.now()));
        notifyObservers(new CoffeeEvent(orderId, coffeeType, CoffeeEvent.Status.READY, Instant.now()));
    }

    public void deliverOrder(String orderId, String coffeeType) {
        notifyObservers(new CoffeeEvent(orderId, coffeeType, CoffeeEvent.Status.DELIVERED, Instant.now()));
    }

    public void cancelOrder(String orderId, String coffeeType) {
        notifyObservers(new CoffeeEvent(orderId, coffeeType, CoffeeEvent.Status.CANCELLED, Instant.now()));
    }
}
