package Prac3;

public class PercentageDiscount implements DiscountRule {
    public double applyDiscount(double price) {
        return price * 0.9;
    }
}
