package lesson17;

import java.io.File;
import java.util.Date;

public class FileExample {

    public static void main(String[] args) {
        File file = new File("/Users/karen/Data/lessons/Java-2025/JavaCore/src/lessons/lesson13/");
//        System.out.println(File.separator);
//
//        System.out.println(file.isFile());

//        if(file.isDirectory()) {
//            File[] list = file.listFiles();
//            for (File s : list) {
//                System.out.println(s.getName() + "isFile = " + s.isFile());
//            }
//        }
        Date date = new Date(file.lastModified());
        System.out.println(date);
//        File file1 = new File(file, "poxosFolder/petrosFolder/MartirosFolder");
//        file1.mkdirs();

//        try {
//            System.out.println(file.createNewFile());
//        } catch (IOException e) {
//            System.out.println("can't create a file, try another folder");
//        }
//
//        System.out.println(file.delete());

    }
}
