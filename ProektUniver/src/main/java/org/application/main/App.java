package org.application.main;

import org.application.model.Student;
import org.application.model.University;
import org.application.model.StudyProfile;

public class App {
    public static void main(String[] args) {
        // Создаем экземпляр Университета
        University university = new University(
                "UNIV_001",
                "Московский государственный университет имени Колотушкина",
                "МГУ",
                1854,
                StudyProfile.MEDICINE,
                "Москва, ул. Пушкина, дом 7",
                50000000L
        );

        // Создаем экземпляр Студента
        Student student = new Student(
                "Иванов Иван Иванович",
                "UNIV_001",
                3,
                85.5f,
                false
        );

        // Печать объектов
        System.out.println(university);
        System.out.println(student);
    }
}