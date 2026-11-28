package task4;

/** VIP customers get 10% off. */
public class VipDiscount implements DiscountPolicy {

    private static final double VIP_RATE = 0.10;

    @Override
    public double apply(double subtotal) {
        return subtotal - subtotal * VIP_RATE;
    }
}
