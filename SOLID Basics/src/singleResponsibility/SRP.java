package singleResponsibility;

import singleResponsibility.example.nosrp.EmployeeNoSRP;
import singleResponsibility.example.srp.Employee;
import singleResponsibility.example.srp.Reports;
import singleResponsibility.practice.nosrp.UserNoSRP;
import singleResponsibility.practice.srp.UserService;
import utils.Utils;

public class SRP extends Utils {

    public static void main(String[] args) {

        msg("Sem SRP");

        EmployeeNoSRP employeeNoSRP =
                new EmployeeNoSRP("Alain", "Programador");
        employeeNoSRP.generateReport();

        msg("Com SRP");

        Employee employee =
                new Employee("Juan", "Contador");

        Reports reports = new Reports();
        reports.generateReport(employee);

        msg("Exercício SRP");

        msg("Sem SRP");

        UserNoSRP userNoSRP = new UserNoSRP();
        userNoSRP.createUser("Maria", "maria@frogames.com");

        msg("Com SRP");

        UserService userService = new UserService();
        userService.createUser("Maria", "maria@frogames.com");
    }
}