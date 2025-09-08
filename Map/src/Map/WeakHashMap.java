package Map;
//if key are not used in anywhere innthe program it will be removwwd from it with value.
import java.util.*;
public class WeakHashMap {
    public static void main(String[] args) {
        Map<Object, String> restaurantCache = new WeakHashMap<>();
        Object key1 = new Object();
        restaurantCache.put(key1, "The Spicy Grill - Trending Today");

        System.out.println("Before GC: " + restaurantCache);
        key1 = null; // Remove strong reference to key1
        System.gc(); // Request garbage collection

        // Pause to let garbage collection work
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        System.out.println("After GC: " + restaurantCache);
    }
}