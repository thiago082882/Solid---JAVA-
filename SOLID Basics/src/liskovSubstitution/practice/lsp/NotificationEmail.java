package liskovSubstitution.practice.lsp;


public class NotificationEmail extends Notification {
    @Override
    public void send(String message) {
        System.out.println("Enviando notificação por email: " + message);
    }
}
