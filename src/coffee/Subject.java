package coffee;

/**
 * Интерфейс наблюдаемого субъекта.
 * Определяет методы подписки, отписки и уведомления наблюдателей.
 */
public interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(CoffeeEvent event);
}
