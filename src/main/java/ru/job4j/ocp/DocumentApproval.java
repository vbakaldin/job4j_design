package ru.job4j.ocp;

public class DocumentApproval {

    public void approve(String documentType) {
        if ("Договор".equals(documentType)) {
            System.out.println("Отправить юристу");
            System.out.println("Отправить директору");
        } else if ("Счет".equals(documentType)) {
            System.out.println("Отправить бухгалтеру");
        } else if ("Заявление".equals(documentType)) {
            System.out.println("Отправить руководителю отдела");
        }
    }
}