package FileHandling;

import java.io.FileWriter;
import java.io.IOException;
//create new file and write the message in that file.
public class FileWrite {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("newfile.txt");
            writer.write("Hello, this is a file handling example!");
            writer.close(); // Important to close the file
            System.out.println("Data written successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
