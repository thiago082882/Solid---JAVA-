package liskovSubstitution;

import liskovSubstitution.example.lsp.Rectangle;
import liskovSubstitution.example.lsp.Square;
import liskovSubstitution.example.lsp.alt.Bicycle;
import liskovSubstitution.example.lsp.alt.Car;
import liskovSubstitution.example.lsp.alt.Transport;
import liskovSubstitution.example.nolsp.PentagonNoLSP;
import liskovSubstitution.example.nolsp.RectangleNoLSP;
import liskovSubstitution.practice.lsp.Notification;
import liskovSubstitution.practice.lsp.NotificationEmail;
import liskovSubstitution.practice.lsp.NotificationSMS;
import liskovSubstitution.practice.nolsp.NotificationEmailNoLSP;
import liskovSubstitution.practice.nolsp.NotificationSMSNoLSP;
import utils.Utils;

public class LSP extends Utils {

    public static void main(String[] args) {

        msg("Sem LSP");

        RectangleNoLSP rectangleNoLSP = new RectangleNoLSP();
        rectangleNoLSP.setWidth(20);
        rectangleNoLSP.setHeight(10);
        msg("Área do retângulo: " + rectangleNoLSP.getArea());

        PentagonNoLSP pentagonNoLSP = new PentagonNoLSP();
        pentagonNoLSP.setMeasurement(5);
        msg("Área do pentágono: " + pentagonNoLSP.getArea());

        msg("Com LSP");

        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(20);
        rectangle.setHeight(10);
        msg("Área do retângulo: " + rectangle.getArea());

        rectangle = new Square();
        rectangle.setHeight(20);
        msg("Área do quadrado: " + rectangle.getArea());

        msg("Exemplo extra de LSP");

        Transport transport = new Bicycle();
        transport = new Car();
        transport.move();

        msg("Exercício LSP");

        msg("Sem LSP");

        NotificationEmailNoLSP notificationEmailNoLSP =
                new NotificationEmailNoLSP();

        notificationEmailNoLSP.send("Aviso para segunda-feira...");

        // notificationEmailNoLSP = new NotificationSMSNoLSP();

        msg("Com LSP");

        Notification notification = new Notification();
        notification.send("Aviso geral...");

        notification = new NotificationEmail();
        notification.send("Aviso para segunda-feira...");

        notification = new NotificationSMS();
        notification.send("Alerta por SMS...");
    }
}