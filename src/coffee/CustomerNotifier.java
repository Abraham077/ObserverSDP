package coffee;

/**
 * Наблюдатель, уведомляющий клиента о статусе его заказа.
 */
public class CustomerNotifier implements Observer {

    private final String customerName;

    public CustomerNotifier(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public void update(CoffeeEvent event) {
        switch (event.getStatus()) {
            case READY:
                System.out.printf("[Customer %s] Ваш кофе '%s' готов! (Заказ #%s)%n",
                        customerName, event.getCoffeeType(), event.getOrderId());
                break;
            case DELIVERED:
                System.out.printf("[Customer %s] Заказ #%s доставлен. Спасибо!%n",
                        customerName, event.getOrderId());
                break;
            case CANCELLED:
                System.out.printf("[Customer %s] Ваш заказ #%s был отменён.%n",
                        customerName, event.getOrderId());
                break;
            default:
                break;
        }
    }
}
