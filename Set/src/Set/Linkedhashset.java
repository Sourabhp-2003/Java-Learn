package Set;

import java.util.LinkedHashSet;

public class Linkedhashset {
	public static void main(String[] args) {
	 LinkedHashSet<Integer> lhs = new LinkedHashSet<>();

     lhs.add(100);
     lhs.add(125);
     lhs.add(200);
   
     System.out.println(lhs);//[100, 125, 200]
}
}
