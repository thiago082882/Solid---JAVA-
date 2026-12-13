package interfaceSegregation.example.isp;

public class Employee implements Report, Payment {

    @Override
    public void calculatePayment() {
        System.out.println("Calculando pagamento do funcionário");
    }

    @Override
    public void generateReport() {
        System.out.println("Gerando relatório do funcionário");
    }
}