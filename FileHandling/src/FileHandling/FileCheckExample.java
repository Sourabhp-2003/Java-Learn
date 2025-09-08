package FileHandling;

import java.io.File;

public class FileCheckExample {
    public static void main(String[] args) {
        File file = new File("newfile.txt");

        if(file.exists()) {
            System.out.println("File exists.");
        } else {
            System.out.println("File not found.");
        }
    }
}

