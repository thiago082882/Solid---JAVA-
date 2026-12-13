package singleResponsibility.example.nosrp;


public class EmployeeNoSRP {
    private String name;
    private String role;

    public EmployeeNoSRP(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void generateReport() {
        System.out.println("Gerando relatório de: " + role + " " + name);
    }
}
