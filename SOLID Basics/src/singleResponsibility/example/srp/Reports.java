package singleResponsibility.example.srp;


public class Reports {
    public void generateReport(Employee employee) {
        System.out.println("Gerando relatório de: " + employee.getRole() + " " + employee.getName());
    }
}
