package dependencyInversion.practice.dip;


public class MessengerSMS implements Messenger {
    @Override
    public void sendMessage(String message) {
        System.out.println("Enviando SMS: " + message);
    }
}
