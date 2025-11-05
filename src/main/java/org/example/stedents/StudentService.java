package org.example.stedents;

import java.util.Iterator;
import java.util.List;

public class StudentService {

    public static void removeLowAndPromote(List<Student> students) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.avg() < 3.0) {
                it.remove();
            } else {
                s.setCourse(s.getCourse() + 1);
            }
        }

    }

    public static void printStudents(List<Student> students, int course) {
        System.out.println("Студенты на курсе " + course + ":");
        for (Student s : students) {
            if (s.getCourse() == course) {
                System.out.println(s.getName());
            }
        }
    }
}