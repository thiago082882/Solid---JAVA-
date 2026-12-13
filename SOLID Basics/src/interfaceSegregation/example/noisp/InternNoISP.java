package interfaceSegregation.example.noisp;

public class InternNoISP implements TasksNoISP {

    @Override
    public void generateReport() {
        System.out.println("Gerando relatório do estagiário");
    }

    @Override
    public void calculatePayment() {
        System.out.println("Não há pagamento :(");
    }
}