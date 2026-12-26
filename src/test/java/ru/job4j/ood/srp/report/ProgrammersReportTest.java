package ru.job4j.ood.srp.report;

import org.junit.jupiter.api.Test;
import ru.job4j.ood.srp.formatter.ReportDateTimeParser;
import ru.job4j.ood.srp.model.Employee;
import ru.job4j.ood.srp.store.MemoryStore;
import ru.job4j.ood.srp.store.Store;

import java.util.Calendar;
import java.util.GregorianCalendar;

import static org.assertj.core.api.Assertions.assertThat;

public class ProgrammersReportTest {

    @Test
    public void whenEmployeeThenShowCVS() {
        Store store = new MemoryStore();
        Calendar hired = new GregorianCalendar(2024, Calendar.JANUARY, 10, 9, 0);
        Calendar fired = new GregorianCalendar(2025, Calendar.MARCH, 15, 18, 0);
        store.add(new Employee("Ivan", hired, fired, 100));
        store.add(new Employee("Olga", hired, fired, 300));
        store.add(new Employee("Anna", hired, fired, 200));

        Report report = new ProgrammersReport(store, new ReportDateTimeParser());
        String result = report.generate(employee -> true);

        String lineSeparator = System.lineSeparator();
        String expected = "Name;Hired;Fired;Salary" + lineSeparator
                + "Ivan;10:01:2024 09:00;15:03:2025 18:00;100.0" + lineSeparator
                + "Olga;10:01:2024 09:00;15:03:2025 18:00;300.0" + lineSeparator
                + "Anna;10:01:2024 09:00;15:03:2025 18:00;200.0" + lineSeparator;
        assertThat(result).isEqualTo(expected);
    }
}