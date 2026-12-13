package dependencyInversion.practice.dip.alt;


public class AbstractMessengerService {
    private AbstractMessenger messenger;

    public AbstractMessengerService(AbstractMessenger messenger) {
        this.messenger = messenger;
    }

    public void send(String message) {
        messenger.sendMessage(message);
    }
}
