package coffee;

import java.util.HashMap;
import java.util.Map;

/**
 * Наблюдатель, который управляет запасами ингредиентов.
 */
public class InventoryService implements Observer {

    private final Map<String, Integer> stock = new HashMap<>();

    public InventoryService() {
        stock.put("beans_g", 2000);
        stock.put("milk_ml", 5000);
        stock.put("espresso_shots", 50);
    }

    @Override
    public synchronized void update(CoffeeEvent event) {
        if (event.getStatus() == CoffeeEvent.Status.RECEIVED) {
            useIngredients(event.getCoffeeType());
        } else if (event.getStatus() == CoffeeEvent.Status.CANCELLED) {
            System.out.printf("[Inventory] Отмена заказа #%s. Ингредиенты не возвращаются.%n", event.getOrderId());
        }
    }

    private void useIngredients(String type) {
        switch (type.toLowerCase()) {
            case "latte":
                change("espresso_shots", -1);
                change("milk_ml", -200);
                break;
            case "espresso":
                change("espresso_shots", -1);
                break;
            case "americano":
                change("espresso_shots", -1);
                change("milk_ml", -50);
                break;
            default:
                change("espresso_shots", -1);
                break;
        }
        System.out.println("[Inventory] Остаток ингредиентов: " + stock);
    }

    private void change(String key, int delta) {
        stock.put(key, stock.getOrDefault(key, 0) + delta);
    }
}
