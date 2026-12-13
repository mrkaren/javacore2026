package lesson20;

import lesson19.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ListSortExample {

    public static void main(String[] args) {
        List<Student> studentList = new ArrayList<>();

        Student student = new Student("A2", "poxos", "poxosyan", 11);
        Student student2 = new Student("A1", "petros", "poxosyan", 9);
        Student student3 = new Student("A3", "petros", "poxosyan", 15);

        studentList.add(student);
        studentList.add(student2);
        studentList.add(student3);

        studentList.sort(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getId().compareTo(o2.getId());
            }
        });

        for (Student st : studentList) {
            System.out.println(st);
        }

    }
}
