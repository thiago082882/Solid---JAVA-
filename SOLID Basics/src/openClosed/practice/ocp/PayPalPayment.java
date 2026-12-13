package openClosed.practice.ocp;


public class PayPalPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Pagando com PayPal: $" + amount);
    }
}
