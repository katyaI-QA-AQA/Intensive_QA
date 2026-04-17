package org.example;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainSample {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        students.add(new Student("Петр", "15A", 1, List.of(4, 4, 3, 2, 4)));
        students.add(new Student("Иван", "15B", 1, List.of(2, 3, 2, 1, 4)));
        students.add(new Student("Женя", "15C", 2, List.of(5, 4, 5, 3, 4)));

        students.removeIf(s -> s.getAverageGrade() < 3.0);
        promoteAll(students);
        printStudents(students, 2);
        printStudents(students, 3);

        PhoneDirectory myBook = new PhoneDirectory();
        myBook.add("Иванов", "+375 29 123 11 11");
        myBook.add("Петров", "+375 33 123 12 12");
        myBook.add("Иванов", "+375 29 123 12 12");

        System.out.println("Телефоны Иванова: " + myBook.get("Иванов"));
        System.out.println("Телефоны Сидорова: " + myBook.get("Сидоров"));
    }

    public static void promoteAll(Set<Student> students) {
        for (Student s : students) {
            s.course++;
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Ищем студентов " + course + " курса:");
        for (Student s : students) {
            if (s.course == course) {
                System.out.println("- " + s.name);
            }
        }
    }
}