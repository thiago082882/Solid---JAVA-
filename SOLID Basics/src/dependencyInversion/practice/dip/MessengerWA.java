package dependencyInversion.practice.dip;


public class MessengerWA implements Messenger {
    @Override
    public void sendMessage(String message) {
        System.out.println("Enviando WhatsApp: " + message);
    }
}
