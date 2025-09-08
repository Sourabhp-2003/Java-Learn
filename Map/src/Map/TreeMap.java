package Map;

import java.util.TreeMap;  // import Java's TreeMap
//key should be unique not duplicate and print in sorted array.
//output in {} bracket.
public class TreeMap {
    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>();

        tm.put(100, "A");
        tm.put(200, "B");
        tm.put(300, "C");
        tm.put(100, "D");  // overwrites value for key 100

        System.out.println(tm);
        // Output: {100=D, 200=B, 300=C}  (keys are sorted in ascending order)
    }
}
