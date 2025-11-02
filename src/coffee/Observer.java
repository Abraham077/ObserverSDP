package coffee;

/**
 * Интерфейс наблюдателя.
 * Все подписчики реализуют этот интерфейс, чтобы получать обновления от CoffeeMachine.
 */
public interface Observer {
    void update(CoffeeEvent event);
}
