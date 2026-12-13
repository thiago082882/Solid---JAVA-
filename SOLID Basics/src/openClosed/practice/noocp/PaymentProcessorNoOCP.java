package openClosed.practice.noocp;


public class PaymentProcessorNoOCP {
    private CardPaymentNoOCP cardPayment;
    //private PayPalPaymentNoOCP payPalPayment;

    public void setCardPayment(CardPaymentNoOCP cardPayment) {
        this.cardPayment = cardPayment;
    }

    public void pay(double amount) {
        cardPayment.pay(amount);
    }
}
