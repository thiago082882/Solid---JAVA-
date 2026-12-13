package interfaceSegregation.example.noisp;

public class EmployeeNoISP implements TasksNoISP {

    @Override
    public void generateReport() {
        System.out.println("Gerando relatório do funcionário");
    }

    @Override
    public void calculatePayment() {
        System.out.println("Calculando pagamento do funcionário");
    }
}