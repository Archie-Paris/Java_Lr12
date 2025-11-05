package org.example.stedents;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class school {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(Arrays.asList(
                new Student("Иванов И.И.", "Группа-1", 1, Arrays.asList(4, 5, 3, 4)),
                new Student("Петров П.П.", "Группа-1", 2, Arrays.asList(2, 2, 3)),
                new Student("Сидорова А.А.", "Группа-2", 3, Arrays.asList(5, 5, 5)),
                new Student("Карпач А.О.", "Группа-3", 1, Arrays.asList(3, 3, 3))
        ));

        System.out.println("До обработки:");
        for (Student s : students) System.out.println(s);

        StudentService.removeLowAndPromote(students);

        System.out.println("\nПосле удаления <3 и перевода на следующий курс:");
        for (Student s : students) System.out.println(s);

        System.out.println();
        StudentService.printStudents(students, 2);
    }
}
