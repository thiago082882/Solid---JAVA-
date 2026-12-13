package openClosed.practice.ocp;


public class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Pagando com carteira: $" + amount);
    }
}
