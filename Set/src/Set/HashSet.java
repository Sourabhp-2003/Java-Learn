package Set;
//bucket number we use to insert the data.
//We Cant Predeict the output here in hashset.
public class HashSet {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();

        hs.add(100);
        hs.add(25);
        hs.add(75);
        hs.add(45);

        System.out.println(hs);
        // Output: [100, 25, 75, 45] (order is NOT guaranteed)
    }
}
