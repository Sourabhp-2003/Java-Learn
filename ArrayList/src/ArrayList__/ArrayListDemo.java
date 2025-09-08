package ArrayList__;

import java.util.ArrayList;
import java.util.Iterator;
//Collection Start From here.....
//1.ArrayList
// Dynamic Array
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Object> al = new ArrayList<>();

        al.add(100);
        al.add(200);
        al.add(300);
        al.add("Hello");
        al.add(true);
        al.add(3.147);
        al.add(2, 999);

        System.out.println(al);
System.out.println("==================================");
        for (Object x : al) {
            System.out.println(x);
        }
        System.out.println("==================================");

        System.out.println(al.get(2));
        System.out.println(al.contains(999));
        System.out.println(al.remove(2));
        System.out.println(al.set(2, 99999)); // replace
        System.out.println("==================================");

        Iterator<Object> itr = al.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
