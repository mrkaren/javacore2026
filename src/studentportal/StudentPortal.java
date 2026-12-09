package studentportal;

import studentportal.model.Course;
import studentportal.model.Student;
import studentportal.model.User;
import studentportal.model.UserType;
import studentportal.storage.CourseStorage;
import studentportal.storage.StudentStorage;
import studentportal.storage.UserStorage;
import studentportal.util.SerializeUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class StudentPortal implements Commands {

    private static Scanner scanner = new Scanner(System.in);
    private static StudentStorage studentStorage;
    private static CourseStorage courseStorage;
    private static UserStorage userStorage = new UserStorage();

    public static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public static void main(String[] args) throws ParseException {
        boolean isRun = true;
        deserializeStorages();


        while (isRun) {
            System.out.println("Please input 0 for exit");
            System.out.println("Please input 1 for login");
            System.out.println("Please input 2 for register");
            String command = scanner.nextLine();
            switch (command) {
                case "0":
                    isRun = false;
                    break;
                case "1":
                    login();
                    break;
                case "2":
                    register();
                    break;
                default:
                    System.out.println("invalid command");
            }
        }


    }

    private static void register() {
        System.out.println("Please input name,email,password,userType");
        String userDataStr = scanner.nextLine();
        String[] userDataArr = userDataStr.split(",");
        if (userStorage.getByEmail(userDataArr[0]) != null) {
            System.out.println("User already exists!!!");
            return;
        }
        User user = new User(userDataArr[0], userDataArr[1], userDataArr[2], UserType.valueOf(userDataArr[3]));
        userStorage.add(user);
        System.out.println("success!");
    }

    private static void login() {
        System.out.println("please input email,password");
        String emailPass = scanner.nextLine();
        String[] emailPassArr = emailPass.split(",");
        User byEmail = userStorage.getByEmail(emailPassArr[0]);
        if (byEmail != null && byEmail.getPassword().equals(emailPassArr[1])) {
            System.out.println("welcome " + byEmail.getName());
            if (byEmail.getUserType() == UserType.ADMIN) {
                adminLogin();
            } else {
                userLogin();
            }
        }else {
            System.out.println("Wrong username or password");
        }

    }

    private static void userLogin() {
        boolean isRun = true;

        while (isRun) {
            Commands.printCommands();

            String command = scanner.nextLine();
            switch (command) {
                case EXIT:
                    isRun = false;
                    break;
                case ADD_STUDENT:
                    addStudent();
                    break;
                case PRINT_ALL_STUDENTS:
                    studentStorage.print();
                    break;
                case SEARCH_STUDENTS:
                    searchStudent();
                    break;
                case SEARCH_STUDENTS_BY_COURSE:
                    searchStudentByCourse();
                    break;
                case ADD_COURSE:
                    addCourse();
                    break;
                case PRINT_ALL_COURSES:
                    courseStorage.print();
                    break;
                default:
                    System.out.println("command not found!");

            }
        }
    }

    private static void adminLogin() {
        boolean isRun = true;
        while (isRun) {
            Commands.printCommands();

            String command = scanner.nextLine();
            switch (command) {
                case EXIT:
                    isRun = false;
                    break;
                case ADD_STUDENT:
                    addStudent();
                    break;
                case PRINT_ALL_STUDENTS:
                    studentStorage.print();
                    break;
                case SEARCH_STUDENTS:
                    searchStudent();
                    break;
                case SEARCH_STUDENTS_BY_COURSE:
                    searchStudentByCourse();
                    break;
                case ADD_COURSE:
                    addCourse();
                    break;
                case PRINT_ALL_COURSES:
                    courseStorage.print();
                    break;
                default:
                    System.out.println("command not found!");

            }
        }
    }

    private static void deserializeStorages() {
        courseStorage = SerializeUtil.deserializeCourseStorage();
        studentStorage = SerializeUtil.deserializeStudentStorage();
    }

    private static void addCourse() {
        System.out.println("Please input course name,teacherName,price,startDate(dd/MM/yyyy)");

        String courseDataStr = scanner.nextLine();
        String[] courseDataArr = courseDataStr.split(",");

        if (courseDataArr.length < 4) {
            System.out.println("Invalid number of inputs, pls try again");
            return;
        }

        Course course = new Course();
        course.setName(courseDataArr[0]);
        course.setTeacherName(courseDataArr[1]);
        double price;
        try {
            price = Double.parseDouble(courseDataArr[2]);
        } catch (NumberFormatException e) {
            price = 0;
        }
        course.setPrice(price);

        Date startDate;
        try {
            startDate = sdf.parse(courseDataArr[3]);
        } catch (ParseException e) {
            System.out.println("Date format is invalid. Start date will be null");
            startDate = null;
        }
        course.setStartDate(startDate);

        courseStorage.add(course);

        System.out.println("Course added!");
        SerializeUtil.serializeCourseStorage(courseStorage);
    }

    private static void searchStudentByCourse() {
        System.out.println("please choose course from list");
        courseStorage.print();

        String courseName = scanner.nextLine();
        Course course = courseStorage.getCourseByName(courseName);
        if (course == null) {
            System.out.println("please input valid course name");
            return;
        }

        studentStorage.searchByCourse(course);
    }

    private static void searchStudent() {
        System.out.println("Please input keyword");
        String keyword = scanner.nextLine();
        studentStorage.search(keyword);
    }

    private static void addStudent() {
        System.out.println("please choose course from list");
        courseStorage.print();

        String courseName = scanner.nextLine();
        Course course = courseStorage.getCourseByName(courseName);
        if (course == null) {
            System.out.println("please input valid course name");
            return;
        }

        System.out.println("Please input name,surname,phone");
        String studentDataStr = scanner.nextLine();
        String[] studentDataArr = studentDataStr.split(",");


        Student student = new Student(studentDataArr[0],
                studentDataArr[1],
                studentDataArr[2],
                course);

        studentStorage.add(student);
        System.out.println("Student added!!!");

        SerializeUtil.serializeStudentStorage(studentStorage);

    }
}
