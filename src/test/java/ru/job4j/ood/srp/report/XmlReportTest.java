package ru.job4j.ood.srp.report;

import jakarta.xml.bind.JAXBException;
import org.junit.jupiter.api.Test;
import ru.job4j.ood.srp.formatter.ReportDateTimeParser;
import ru.job4j.ood.srp.model.Employee;
import ru.job4j.ood.srp.store.MemoryStore;
import ru.job4j.ood.srp.store.Store;

import java.util.Calendar;
import java.util.GregorianCalendar;

import static org.assertj.core.api.Assertions.assertThat;

public class XmlReportTest {

    @Test
    public void whenGenerateReportThenReturnXml() throws JAXBException {
        Store store = new MemoryStore();
        Calendar hired = new GregorianCalendar(2024, Calendar.JANUARY, 10, 9, 0);
        Calendar fired = new GregorianCalendar(2025, Calendar.MARCH, 15, 18, 0);
        store.add(new Employee("Ivan", hired, fired, 100));
        store.add(new Employee("Olga", hired, fired, 300));
        store.add(new Employee("Anna", hired, fired, 200));
        Report report = new XmlReport(store, new ReportDateTimeParser());

        String result = report.generate(employee -> true);

        String expected = """
                <?xml version="1.0" encoding="UTF-8" standalone="yes"?>
                <employees>
                    <employee>
                        <name>Ivan</name>
                        <hired>10:01:2024 09:00</hired>
                        <fired>15:03:2025 18:00</fired>
                        <salary>100.0</salary>
                    </employee>
                    <employee>
                        <name>Olga</name>
                        <hired>10:01:2024 09:00</hired>
                        <fired>15:03:2025 18:00</fired>
                        <salary>300.0</salary>
                    </employee>
                    <employee>
                        <name>Anna</name>
                        <hired>10:01:2024 09:00</hired>
                        <fired>15:03:2025 18:00</fired>
                        <salary>200.0</salary>
                    </employee>
                </employees>
                """;
        assertThat(result).isEqualToNormalizingNewlines(expected);
    }
}
