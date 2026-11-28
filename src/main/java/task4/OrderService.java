package task4;

public class OrderService {

    private final DiscountPolicy discountPolicy;
    private final OrderRepository repository;

    public OrderService(DiscountPolicy discountPolicy, OrderRepository repository) {
        this.discountPolicy = discountPolicy;
        this.repository = repository;
    }

    /** Pure calculation: it must NOT touch the database. */
    public double calculateTotal(double subtotal) {
        return discountPolicy.apply(subtotal);
    }

    /** Calculates the total and then saves it. */
    public double placeOrder(double subtotal) {
        double total = calculateTotal(subtotal);
        repository.save(total);
        return total;
    }
}
