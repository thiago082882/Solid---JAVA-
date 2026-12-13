package liskovSubstitution.practice.lsp;


public class NotificationSMS extends Notification {
    @Override
    public void send(String message) {
        System.out.println("Enviando notificação por SMS: " + message);
    }
}
