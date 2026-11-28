package task4;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 4: OrderService (run OrderServiceTest for the JUnit test) ===");

        OrderRepository consoleRepository = total -> System.out.println("[Database] saved total " + total);
        OrderService service = new OrderService(new VipDiscount(), consoleRepository);

        System.out.println("VIP total for 1000.0 = " + service.calculateTotal(1000.0));
        service.placeOrder(1000.0);
    }
}
