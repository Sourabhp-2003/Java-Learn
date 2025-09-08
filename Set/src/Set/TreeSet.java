package Set;

public class TreeSet {
    public static void main(String[] args) {
        TreeSet ts = new TreeSet();

        ts.add(100);
        ts.add(25);
        ts.add(75);
        ts.add(150);

        System.out.println(ts);  
        // Output: [25, 75, 100, 150]  (sorted order)
    }
}
