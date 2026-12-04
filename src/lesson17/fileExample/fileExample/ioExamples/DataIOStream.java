package lesson17.fileExample.fileExample.ioExamples;

import java.io.*;

public class DataIOStream {

    private static final String FILE_PATH = "/Users/karen/Data/lessons/java&ai2026/JavaCore/src/lesson17/fileExample/fileExample/ioExamples/file/example.txt";

    public static void main(String[] args) throws IOException {
//        write();
        read();
    }


    public static void write() {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(FILE_PATH))) {
            out.writeUTF("888");

        } catch (IOException e) {
            e.printStackTrace();

        }

    }

    public static void read() {
        try (DataInputStream inputStream = new DataInputStream(new FileInputStream(FILE_PATH))) {
            System.out.println(inputStream.readUTF());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
