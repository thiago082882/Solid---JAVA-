package dependencyInversion.practice.nodip;


public class MessengerWANoDIP {
    public void sendMessage(String message) {
        System.out.println("Enviando WhatsApp: " + message);
    }
}
