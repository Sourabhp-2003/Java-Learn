package Map;
//map is an separate hirarchy.
//output in {} bracket.
//Key duplicates are not allowed, value are allowed.
//its has an key value pair.
//here we use put method inplace of add.
//hashing is happen on key.
import java.util.HashMap;  // Import Java's HashMap

public class HashMap {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<>();

        hm.put(100, "A");
        hm.put(200, "B");
        hm.put(300, "C");
        hm.put(100, "D");  // Overwrites key 100 with value "D"

        System.out.println(hm);
        // Example Output: {200=B, 100=D, 300=C}
    }
}
