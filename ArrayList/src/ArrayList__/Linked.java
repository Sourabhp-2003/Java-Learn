package ArrayList__;

import java.util.LinkedList;
//Dispercive Memory and work same like ArrayList.
public class Linked {
public static void main(String[] args) {
	LinkedList ll= new LinkedList();
	ll.add(100);
	ll.add("Raju");
	ll.add(true);
	ll.add(3.147);
	System.out.println(ll);//[100, Raju, true, 3.147]
	ll.remove(1);
	System.out.println(ll);//[100, true, 3.147]
	ll.set(2, 200);
	System.out.println(ll);//[100, true, 200]
	System.out.println(ll.contains(3.147));//false
	System.out.println(ll.peek());//100
	System.out.println(ll);//[100, true, 200]
	System.out.println(ll.pop());//100
	System.out.println(ll);//[true, 200]
	System.out.println(ll.getFirst());
	System.out.println(ll.getLast());
	LinkedList ll2= new LinkedList();
	ll.add(100);
	ll.add(200);
	ll.add(300);
	ll2.add(100);
	ll2.add("true");
	System.out.println("ll-->"+ll);
	System.out.println("ll2-->"+ll2);
//	ll-->[true, 200, 100, 200, 300]
//	ll2-->[100, true]
	System.out.println("=======================");
	ll.retainAll(ll2);
	System.out.println("ll-->"+ll);
	System.out.println("ll2-->"+ll2);
//	ll-->[100]
//	ll2-->[100, true]
	System.out.println("=======================");
ll2.addAll(ll);
System.out.println("ll-->"+ll);
System.out.println("ll2-->"+ll2);
//ll-->[100]
//ll2-->[100, true, 100]	
}
}
