package task3;

public class PaymentProcessor {

    public void charge(String txId, double amount) {
        TraceContext.put(txId);            // like MDC.put("traceId", txId)
        try {
            log("Processing payment...");
            if (amount <= 0) {
                throw new IllegalArgumentException("amount must be positive, got " + amount);
            }
            log("Charged PKR " + amount);
        } finally {
            TraceContext.clear();          // like MDC.clear(), runs even when charge() fails
            System.out.println("Context Cleared");
        }
    }

    // Every log line automatically carries the current trace id.
    private void log(String message) {
        System.out.println("[TraceID: " + TraceContext.get() + "] " + message);
    }
}
