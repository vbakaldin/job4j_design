package ru.job4j.ood.srp.report;

import org.json.JSONArray;
import org.json.JSONObject;
import ru.job4j.ood.srp.formatter.DateTimeParser;
import ru.job4j.ood.srp.model.Employee;
import ru.job4j.ood.srp.store.Store;

import java.util.Calendar;
import java.util.function.Predicate;

public class JsonReport implements Report {
    private final Store store;
    private final DateTimeParser<Calendar> dateTimeParser;

    public JsonReport(Store store, DateTimeParser<Calendar> dateTimeParser) {
        this.store = store;
        this.dateTimeParser = dateTimeParser;
    }

    @Override
    public String generate(Predicate<Employee> filter) {
        JSONArray employees = new JSONArray();
        for (Employee employee : store.findBy(filter)) {
            JSONObject person = new JSONObject();
            person.put("name", employee.getName());
            person.put("hired", dateTimeParser.parse(employee.getHired()));
            person.put("fired", dateTimeParser.parse(employee.getFired()));
            person.put("salary", employee.getSalary());
            employees.put(person);
        }
        return employees.toString(2);
    }
}
