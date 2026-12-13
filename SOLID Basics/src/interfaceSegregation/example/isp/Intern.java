package interfaceSegregation.example.isp;

public class Intern implements Report {

    @Override
    public void generateReport() {
        System.out.println("Gerando relatório do estagiário");
    }
}