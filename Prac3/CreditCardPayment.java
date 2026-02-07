package Prac3;

public class CreditCardPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid by credit card: " + amount);
    }
}
