package serilization_Deserilization;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class SerializeExample {
    public static void main(String[] args) {
        Student student = new Student("Sourabh", 22);

        try {
            FileOutputStream fileOut = new FileOutputStream("student.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(student); // Serialize the object
            out.close();
            fileOut.close();
            System.out.println("Student object has been serialized");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
