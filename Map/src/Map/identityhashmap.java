package Map;

import java.util.*;

public class identityhashmap {
    public static void main(String[] args) {
        Map<String, String> restaurantMap = new IdentityHashMap<>();
      //both are different object in memory.
        String restaurant1 = new String("Burger Haven");
        String restaurant2 = new String("Burger Haven");

        restaurantMap.put(restaurant1, "Rating: 4.5");
        restaurantMap.put(restaurant2, "Rating: 4.7");

        System.out.println("IdentityHashMap: " + restaurantMap);
    }
}