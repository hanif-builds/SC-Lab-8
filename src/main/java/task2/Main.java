package task2;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Fail-Fast and Immutable Boundaries ===");

        System.out.println("\n--- 1. Valid transfer ---");
        BankTransfer ok = new BankTransfer("PK01-1111", "PK02-2222", new BigDecimal("2500.00"));
        System.out.println("Created: " + ok);

        System.out.println("\n--- 2. Negative amount ---");
        try {
            new BankTransfer("PK01-1111", "PK02-2222", new BigDecimal("-50.00"));
        } catch (RuntimeException e) {
            e.printStackTrace();
        }

        System.out.println("\n--- 3. Null account ---");
        try {
            new BankTransfer(null, "PK02-2222", new BigDecimal("100.00"));
        } catch (RuntimeException e) {
            e.printStackTrace();
        }

        System.out.println("\n--- 4. Zero amount ---");
        try {
            new BankTransfer("PK01-1111", "PK02-2222", BigDecimal.ZERO);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }
}
