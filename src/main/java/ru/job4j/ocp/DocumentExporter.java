package ru.job4j.ocp;

public class DocumentExporter {

    public void export(String document, String format) {
        switch (format) {
            case "PDF" -> System.out.println("Экспорт в PDF: " + document);
            case "DOCX" -> System.out.println("Экспорт в DOCX: " + document);
            case "XLSX" -> System.out.println("Экспорт в XLSX: " + document);
            default -> throw new IllegalArgumentException("Неизвестный формат");
        }
    }
}