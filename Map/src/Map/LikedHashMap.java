package Map;

import java.util.LinkedHashMap;
import java.util.Set;
//output in {} bracket.
public class LikedHashMap {
public static void main(String[] args) {
	LinkedHashMap<Integer, String> lhm = new LinkedHashMap<>();

	lhm.put(100, "A");
	lhm.put(200, "B");
	lhm.put(300, "C");
    lhm.put(100, "D");
    Set<Integer> key=lhm.keySet();
    for (Integer x : key) {
		System.out.println(x);//100,200,300
	}
    System.out.println(lhm.values());//[D, B, C]
    System.out.println(lhm);//{100=D, 200=B, 300=C}
}
}
