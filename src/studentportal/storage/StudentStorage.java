package studentportal.storage;

import studentportal.model.Course;
import studentportal.model.Student;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class StudentStorage implements IStudentStorage, Serializable {

    private List<Student> list = new ArrayList<>();

    public void add(Student s) {
        list.add(s);
    }

    public Student getByIndex(int index) {
        return list.get(index);
    }

    public void print() {
        for (Student student : list) {
            System.out.println(student);

        }
    }

    public void search(String keyword) {
        for (Student student : list) {
            if (student.getName().contains(keyword)
                    || student.getSurname().contains(keyword)) {
                System.out.println(student + " ");
            }

        }
    }

    public void searchByCourse(Course course) {
        for (Student student : list) {
            if (student.getCourse().equals(course)) {
                System.out.println(student + " ");
            }
        }
    }
}
