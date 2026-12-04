package studentportal.util;

import studentportal.storage.CourseStorage;
import studentportal.storage.StudentStorage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializeUtil {

    private static final String COURSE_DATA_FILE_PATH = "/Users/karen/Data/lessons/java&ai2026/JavaCore/src/studentportal/data/courseStorage.data";
    private static final String STUDENT_DATA_FILE_PATH = "/Users/karen/Data/lessons/java&ai2026/JavaCore/src/studentportal/data/studentStorage.data";

    public static void serializeCourseStorage(CourseStorage courseStorage) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(COURSE_DATA_FILE_PATH))) {
            objectOutputStream.writeObject(courseStorage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void serializeStudentStorage(StudentStorage studentStorage) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(STUDENT_DATA_FILE_PATH))) {
            objectOutputStream.writeObject(studentStorage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static CourseStorage deserializeCourseStorage() {
        File file = new File(COURSE_DATA_FILE_PATH);
        if (file.exists()) {
            try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(COURSE_DATA_FILE_PATH))) {
                Object o = objectInputStream.readObject();
                if (o instanceof CourseStorage courseStorage) {
                    return courseStorage;
                }
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }

        return new CourseStorage();
    }

    public static StudentStorage deserializeStudentStorage() {
        File file = new File(STUDENT_DATA_FILE_PATH);
        if (file.exists()) {
            try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(STUDENT_DATA_FILE_PATH))) {
                Object o = objectInputStream.readObject();
                if (o instanceof StudentStorage studentStorage) {
                    return studentStorage;
                }
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }

        return new StudentStorage();
    }
}
