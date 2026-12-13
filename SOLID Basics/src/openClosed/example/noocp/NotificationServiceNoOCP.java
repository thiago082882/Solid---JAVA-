package openClosed.example.noocp;


public class NotificationServiceNoOCP {
    private NotifierEmailNoOCP notifierEmail;
    private NotifierSMSNoOCP notifierSMS;

    public void setNotifierEmail(NotifierEmailNoOCP notifierEmail) {
        this.notifierEmail = notifierEmail;
    }

    public void setNotifierSMS(NotifierSMSNoOCP notifierSMS) {
        this.notifierSMS = notifierSMS;
    }

    public void send(String message) {
        notifierEmail.send(message);
    }

    public void sendSMS(String message) {
        notifierSMS.send(message);
    }
}
