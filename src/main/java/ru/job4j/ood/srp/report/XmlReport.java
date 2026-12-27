package ru.job4j.ood.srp.report;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import ru.job4j.ood.srp.formatter.DateTimeParser;
import ru.job4j.ood.srp.model.Employee;
import ru.job4j.ood.srp.store.Store;

import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.function.Predicate;

public class XmlReport implements Report {
    private final Store store;
    private final DateTimeParser<Calendar> dateTimeParser;
    private final Marshaller marshaller;

    public XmlReport(Store store, DateTimeParser<Calendar> dateTimeParser) throws JAXBException {
        this.store = store;
        this.dateTimeParser = dateTimeParser;
        JAXBContext context = JAXBContext.newInstance(Employees.class);
        marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
    }

    @Override
    public String generate(Predicate<Employee> filter) {
        Employees employees = new Employees();
        for (Employee employee : store.findBy(filter)) {
            employees.list.add(new EmployeeReport(employee, dateTimeParser));
        }
        try (StringWriter writer = new StringWriter()) {
            marshaller.marshal(employees, writer);
            return writer.getBuffer().toString();
        } catch (JAXBException | IOException e) {
            throw new IllegalStateException("Cannot generate XML report", e);
        }
    }

    @XmlRootElement(name = "employees")
    public static class Employees {
        @XmlElement(name = "employee")
        private List<EmployeeReport> list = new ArrayList<>();
    }
}