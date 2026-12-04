package lesson16.fileExample;

import java.io.File;
import java.io.IOException;

public class FileExample {

    public static void main(String[] args) throws IOException {

        File folder = new File(
                "/Users/karen/Data/lessons/java&ai2026" +
                        "/JavaCore/src/lesson16/fileExample/folder-example/");


        File file = new File(folder, "poxos.txt");



//        if (!file.exists()) {
//            boolean newFile = file.createNewFile();
//            if (newFile) {
//                System.out.println("file created");
//            }
//        }


//        if (file.isDirectory()) {
//            int i = 0;
//            for (File s : file.listFiles()) {
//                System.out.println(s.getName() + " " + s.length());
//
//                s.delete();
//            }
//        }


    }

}
