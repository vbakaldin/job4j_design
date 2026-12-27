package ru.job4j.ood.srp.report;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import ru.job4j.ood.srp.formatter.DateTimeParser;
import ru.job4j.ood.srp.model.Employee;

import java.util.Calendar;

@XmlAccessorType(XmlAccessType.FIELD)
public class EmployeeReport {
    private String name;
    private String hired;
    private String fired;
    private double salary;

    public EmployeeReport() {
    }

    public EmployeeReport(Employee employee, DateTimeParser<Calendar> parser) {
        this.name = employee.getName();
        this.hired = parser.parse(employee.getHired());
        this.fired = parser.parse(employee.getFired());
        this.salary = employee.getSalary();
    }

    public String getName() {
        return name;
    }

    public String getHired() {
        return hired;
    }

    public String getFired() {
        return fired;
    }

    public double getSalary() {
        return salary;
    }
}
