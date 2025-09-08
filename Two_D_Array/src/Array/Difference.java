package Array;
import java.time.Duration;
import java.time.LocalDateTime;

public class Difference {
    public static void main(String[] args) {
        // Current date and time
        LocalDateTime ldt = LocalDateTime.now();
        System.out.println("Current DateTime: " + ldt);

        // Add 70 seconds
        LocalDateTime ldt60 = ldt.plusSeconds(70);
        System.out.println("After 70 seconds: " + ldt60);

        // Compare times
        System.out.println("Is ldt60 after ldt? " + ldt60.isAfter(ldt));

        // Difference in seconds
        long difference = Duration.between(ldt, ldt60).getSeconds();
        System.out.println("Difference in seconds: " + difference);
    }
}
