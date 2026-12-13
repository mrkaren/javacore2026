package lesson20;

import lesson19.Student;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {

    public static void main(String[] args) {

        Set<Student> studentSet = new TreeSet<>(new StudentIdComparator());

        Student student = new Student("A2", "poxos", "poxosyan", 11);
        Student student2 = new Student("A1", "petros", "poxosyan", 9);
        Student student3 = new Student("A3", "petros", "poxosyan", 15);

        studentSet.add(student);
        studentSet.add(student2);
        studentSet.add(student3);

        for (Student st : studentSet) {
            System.out.println(st);
        }
    }
}
