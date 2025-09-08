package FileHandling;
//it will read from file if line is present in file("file.txt");.
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class FileReadExample {
    public static void main(String[] args) {
        try {
            FileReader fileReader = new FileReader("newfile.txt");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            while((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

            bufferedReader.close(); // Always close the reader
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
