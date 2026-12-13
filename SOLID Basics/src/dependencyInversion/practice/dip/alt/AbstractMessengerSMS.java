package dependencyInversion.practice.dip.alt;


public class AbstractMessengerSMS extends AbstractMessenger {
    @Override
    void sendMessage(String message) {
        System.out.println("Enviando SMS: " + message);
    }
}
