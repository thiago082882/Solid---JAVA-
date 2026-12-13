package dependencyInversion.practice.nodip;


public class MessengerServiceNoDIP {
    private MessengerSMSNoDIP messenger;

    public MessengerServiceNoDIP(MessengerSMSNoDIP messenger) {
        this.messenger = messenger;
    }

    public void send(String message) {
        messenger.sendMessage(message);
    }
}
