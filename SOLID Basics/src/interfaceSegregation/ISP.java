package interfaceSegregation;

import interfaceSegregation.example.isp.Employee;
import interfaceSegregation.example.isp.Intern;
import interfaceSegregation.example.noisp.EmployeeNoISP;
import interfaceSegregation.example.noisp.InternNoISP;
import interfaceSegregation.practice.isp.SmartTelevision;
import interfaceSegregation.practice.isp.Television;
import interfaceSegregation.practice.noisp.SmartTelevisionNoISP;
import interfaceSegregation.practice.noisp.TelevisionNoISP;
import utils.Utils;

public class ISP extends Utils {

    public static void main(String[] args) {

        msg("Sem ISP");

        EmployeeNoISP employeeNoISP = new EmployeeNoISP();
        employeeNoISP.generateReport();
        employeeNoISP.calculatePayment();

        InternNoISP internNoISP = new InternNoISP();
        internNoISP.generateReport();
        internNoISP.calculatePayment();

        msg("Com ISP");

        Employee employee = new Employee();
        employee.generateReport();
        employee.calculatePayment();

        Intern intern = new Intern();
        intern.generateReport();

        msg("Exercício ISP");

        msg("Sem ISP");

        TelevisionNoISP tvNoISP = new TelevisionNoISP();
        tvNoISP.volumeDown();
        tvNoISP.volumeUp();
        tvNoISP.showApps();

        SmartTelevisionNoISP smartTvNoISP = new SmartTelevisionNoISP();
        smartTvNoISP.volumeDown();
        smartTvNoISP.volumeUp();
        smartTvNoISP.showApps();

        msg("Com ISP");

        Television tv = new Television();
        tv.volumeDown();
        tv.volumeUp();

        SmartTelevision smartTv = new SmartTelevision();
        smartTv.volumeDown();
        smartTv.volumeUp();
        smartTv.showApps();
    }
}