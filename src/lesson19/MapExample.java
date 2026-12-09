package lesson19;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MapExample {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Lesson java = new Lesson("Java", "poxos", 22);
        Lesson php = new Lesson("PHP", "petros", 55);
        Lesson mysql = new Lesson("MySql", "petros", 11);

        Student ivan = new Student("A1", "Ivan", "Ivanyan", 11);
        Student vasya = new Student("A2", "Vasya", "Ivanyan", 33);


        Map<Student, List<Lesson>> studentLessonMap = new HashMap<>();

        studentLessonMap.put(ivan, List.of(java, mysql));

        studentLessonMap.put(vasya, List.of(php, mysql, java));

        System.out.println("Please input student name");

        String id = scanner.nextLine();
        Student st = null;

        if (id.equals("A1")) {
            st = ivan;
        } else if (id.equals("A2")) {
            st = vasya;
        } else {
            System.out.println("id not found");
            st = null;
        }

        List<Lesson> lessons = studentLessonMap.get(st);

        System.out.println(lessons);

    }
}
