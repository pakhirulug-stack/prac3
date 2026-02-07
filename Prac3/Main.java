package Prac3;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.addItem("Laptop", 1, 1000);
        order.addItem("Mouse", 2, 50);

        order.setPayment(new PayPalPayment());
        order.setDelivery(new CourierDelivery());

        DiscountCalculator discount = new DiscountCalculator();
        discount.addRule(new PercentageDiscount());

        double total = discount.calculate(order.getTotalPrice());

        order.getPayment().processPayment(total);

        INotification notification = new EmailNotification();
        notification.sendNotification("Your order is processed!");
    }
}