package coffee;


public class Main {
    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine();

        // создаем наблюдателей
        BaristaDisplay barista = new BaristaDisplay();
        CustomerNotifier customer = new CustomerNotifier("Alice");
        InventoryService inventory = new InventoryService();

        machine.registerObserver(barista);
        machine.registerObserver(customer);
        machine.registerObserver(inventory);

        System.out.println("=== Создаём заказ #1001 (Latte) ===");
        machine.createOrder("1001", "latte");

        System.out.println("\n=== Доставка заказа #1001 ===");
        machine.deliverOrder("1001", "latte");

        System.out.println("\n=== Создаём заказ #1002 (Espresso) ===");
        machine.createOrder("1002", "espresso");

        System.out.println("\n=== Отмена заказа #1002 ===");
        machine.cancelOrder("1002", "espresso");

        // отписываем клиента
        machine.removeObserver(customer);

        System.out.println("\n=== Создаём заказ #1003 (Americano) после отписки клиента ===");
        machine.createOrder("1003", "americano");
    }
}
