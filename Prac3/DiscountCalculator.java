package Prac3;

import java.util.List;
import java.util.ArrayList;

public class DiscountCalculator {

    private List<DiscountRule> rules = new ArrayList<>();

    public void addRule(DiscountRule rule) {
        rules.add(rule);
    }

    public double calculate(double price) {
        for (DiscountRule r : rules) {
            price = r.applyDiscount(price);
        }
        return price;
    }
}
