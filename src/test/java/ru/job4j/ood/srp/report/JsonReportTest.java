package ru.job4j.ood.srp.report;

import org.json.JSONArray;
import org.junit.jupiter.api.Test;
import ru.job4j.ood.srp.formatter.ReportDateTimeParser;
import ru.job4j.ood.srp.model.Employee;
import ru.job4j.ood.srp.store.MemoryStore;
import ru.job4j.ood.srp.store.Store;

import java.util.Calendar;
import java.util.GregorianCalendar;

import static org.assertj.core.api.Assertions.assertThat;

public class JsonReportTest {

    @Test
    public void whenGenerateReportThenReturnJson() {
        Store store = new MemoryStore();
        Calendar hired = new GregorianCalendar(2024, Calendar.JANUARY, 10, 9, 0);
        Calendar fired = new GregorianCalendar(2025, Calendar.MARCH, 15, 18, 0);
        store.add(new Employee("Ivan", hired, fired, 100));
        store.add(new Employee("Olga", hired, fired, 300));
        store.add(new Employee("Anna", hired, fired, 200));
        Report report = new JsonReport(store, new ReportDateTimeParser());

        String result = report.generate(employee -> true);

        String expected = """
                [
                  {
                    "name": "Ivan",
                    "hired": "10:01:2024 09:00",
                    "fired": "15:03:2025 18:00",
                    "salary": 100.0
                  },
                  {
                    "name": "Olga",
                    "hired": "10:01:2024 09:00",
                    "fired": "15:03:2025 18:00",
                    "salary": 300.0
                  },
                  {
                    "name": "Anna",
                    "hired": "10:01:2024 09:00",
                    "fired": "15:03:2025 18:00",
                    "salary": 200.0
                  }
                ]
                """;
        JSONArray actual = new JSONArray(result);
        assertThat(actual.similar(new JSONArray(expected))).isTrue();
    }
}
