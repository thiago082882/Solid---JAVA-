package openClosed;

import openClosed.example.noocp.NotificationServiceNoOCP;
import openClosed.example.noocp.NotifierEmailNoOCP;
import openClosed.example.noocp.NotifierSMSNoOCP;
import openClosed.example.ocp.NotificationService;
import openClosed.example.ocp.Notifier;
import openClosed.example.ocp.NotifierEmail;
import openClosed.example.ocp.NotifierSMS;
import openClosed.practice.noocp.CardPaymentNoOCP;
import openClosed.practice.noocp.PayPalPaymentNoOCP;
import openClosed.practice.noocp.PaymentProcessorNoOCP;
import openClosed.practice.ocp.CardPayment;
import openClosed.practice.ocp.PayPalPayment;
import openClosed.practice.ocp.PaymentProcessor;
import utils.Utils;

public class OCP extends Utils {

    public static void main(String[] args) {

        msg("Sem OCP");

        NotifierEmailNoOCP notifierEmailNoOCP = new NotifierEmailNoOCP();
        NotificationServiceNoOCP notificationServiceNoOCP =
                new NotificationServiceNoOCP();

        notificationServiceNoOCP.setNotifierEmail(notifierEmailNoOCP);
        notificationServiceNoOCP.send("Oferta!");

        NotifierSMSNoOCP notifierSMSNoOCP = new NotifierSMSNoOCP();
        notificationServiceNoOCP.setNotifierSMS(notifierSMSNoOCP);
        notificationServiceNoOCP.sendSMS("Código de verificação");

        msg("Com OCP");

        Notifier notifierEmail = new NotifierEmail();
        NotificationService notificationService = new NotificationService();

        notificationService.setNotifier(notifierEmail);
        notificationService.send("Oferta!");

        Notifier notifierSMS = new NotifierSMS();
        notificationService.setNotifier(notifierSMS);
        notificationService.send("Código de verificação");

        msg("Exercício OCP");

        msg("Sem OCP");

        CardPaymentNoOCP cardPaymentNoOCP = new CardPaymentNoOCP();
        PaymentProcessorNoOCP paymentProcessorNoOCP =
                new PaymentProcessorNoOCP();

        paymentProcessorNoOCP.setCardPayment(cardPaymentNoOCP);
        paymentProcessorNoOCP.pay(59.99);

        /*
        PayPalPaymentNoOCP payPalPaymentNoOCP = new PayPalPaymentNoOCP();
        paymentProcessorNoOCP.setCardPayment(payPalPaymentNoOCP);
        */

        msg("Com OCP");

        CardPayment cardPayment = new CardPayment();
        PaymentProcessor paymentProcessor = new PaymentProcessor();

        paymentProcessor.setPaymentMethod(cardPayment);
        paymentProcessor.pay(59.99);

        PayPalPayment payPalPayment = new PayPalPayment();
        paymentProcessor.setPaymentMethod(payPalPayment);
        paymentProcessor.pay(25);
    }
}