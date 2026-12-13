package dependencyInversion.practice.nodip;


public class MessengerSMSNoDIP {
    public void sendMessage(String message) {
        System.out.println("Enviando SMS: " + message);
    }
}
