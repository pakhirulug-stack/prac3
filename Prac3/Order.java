package Prac3;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<OrderItem> items = new ArrayList<>();
    private IPayment payment;
    private IDelivery delivery;

    public void addItem(String name, int qty, double price) {
        items.add(new OrderItem(name, qty, price));
    }

    public void setPayment(IPayment payment) {
        this.payment = payment;
    }

    public IPayment getPayment() {
        return payment;
    }

    public void setDelivery(IDelivery delivery) {
        this.delivery = delivery;
    }

    public IDelivery getDelivery() {
        return delivery;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotalPrice() {
        double total = 0;

        for (OrderItem item : items) {
            total += item.getPrice() * item.getQty();
        }

        return total;
    }
}

