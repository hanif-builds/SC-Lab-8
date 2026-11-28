package task3;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 3: Structured Tracing (simulated MDC) ===");
        PaymentProcessor processor = new PaymentProcessor();

        System.out.println("\n--- Payment 1 ---");
        processor.charge("TX-1001", 2500.0);

        System.out.println("\n--- Payment 2 ---");
        processor.charge("TX-1002", 800.0);

        System.out.println("\n--- Payment 3 (fails, context must still be cleared) ---");
        try {
            processor.charge("TX-1003", -5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Payment failed: " + e.getMessage());
        }

        System.out.println("\nTrace id left on this thread afterwards: " + TraceContext.get());
    }
}
