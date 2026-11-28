package task4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderServiceTest {

    /** A fake database that only remembers whether anyone used it. */
    private static class FakeOrderRepository implements OrderRepository {
        private boolean touched = false;
        private double savedTotal;

        @Override
        public void save(double total) {
            touched = true;
            savedTotal = total;
        }
    }

    @Test
    void calculateTotal_appliesVipDiscount_withoutTouchingDatabase() {
        // Arrange
        FakeOrderRepository repository = new FakeOrderRepository();
        OrderService service = new OrderService(new VipDiscount(), repository);

        // Act
        double total = service.calculateTotal(1000.0);

        // Assert
        assertEquals(900.0, total);
        assertFalse(repository.touched, "calculateTotal must not touch the database");
    }

    // Extra check: proves the fake repository really can detect database use.
    @Test
    void placeOrder_savesTheDiscountedTotal() {
        // Arrange
        FakeOrderRepository repository = new FakeOrderRepository();
        OrderService service = new OrderService(new VipDiscount(), repository);

        // Act
        service.placeOrder(1000.0);

        // Assert
        assertTrue(repository.touched);
        assertEquals(900.0, repository.savedTotal);
    }
}
