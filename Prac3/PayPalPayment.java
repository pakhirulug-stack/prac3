package Prac3;

public class PayPalPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid by PayPal: " + amount);
    }
}
