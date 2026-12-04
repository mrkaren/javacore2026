package lesson17.fileExample.fileExample;


import java.io.File;

public class FileExample {

    public static void main(String[] args) {
        File file = new File("/Users/karen/Data/lessons/java&ai2026/JavaCore/src/lesson16/fileExample/folder-example/folder1");

        if (!file.exists()) {
            file.mkdir();
        }



    }

}
