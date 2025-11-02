package coffee;

/**
 * Наблюдатель, который отображает статусы заказов для баристы.
 */
public class BaristaDisplay implements Observer {
    @Override
    public void update(CoffeeEvent event) {
        switch (event.getStatus()) {
            case RECEIVED:
                System.out.printf("[Barista] Новый заказ #%s: %s%n", event.getOrderId(), event.getCoffeeType());
                break;
            case PREPARING:
                System.out.printf("[Barista] Готовится заказ #%s%n", event.getOrderId());
                break;
            case READY:
                System.out.printf("[Barista] Заказ #%s готов%n", event.getOrderId());
                break;
            case CANCELLED:
                System.out.printf("[Barista] Заказ #%s отменён%n", event.getOrderId());
                break;
            default:
                break;
        }
    }
}
