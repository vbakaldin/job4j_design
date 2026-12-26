package ru.job4j.ood.srp.report;

import org.junit.jupiter.api.Test;
import ru.job4j.ood.srp.model.Employee;
import ru.job4j.ood.srp.store.MemoryStore;
import ru.job4j.ood.srp.store.Store;

import java.util.Calendar;

import static org.assertj.core.api.Assertions.assertThat;

public class HrReportTest {

    @Test
    public void whenEmployeesThenShowSalaryOrder() {
        Store store = new MemoryStore();
        Calendar now = Calendar.getInstance();
        store.add(new Employee("Ivan", now, now, 100));
        store.add(new Employee("Olga", now, now, 300));
        store.add(new Employee("Anna", now, now, 200));

        Report report = new HrReport(store);
        String result = report.generate(employee -> true);

        String lineSeparator = System.lineSeparator();
        String expected = "Name; Salary;" + lineSeparator
                + "Olga 300.0" + lineSeparator
                + "Anna 200.0" + lineSeparator
                + "Ivan 100.0" + lineSeparator;
        assertThat(result).isEqualTo(expected);
    }
}