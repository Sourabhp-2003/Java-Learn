package Queue;

//1.List
//2.Dueue(interface) has a classes  1.arraydeque  2.priorityQueue
public class ArrayDeque {
	public static void main(String[] args) {
		ArrayDeque ad = new ArrayDeque();
		ad.add(100);
		ad.add(200);
		ad.add(300);
		System.out.println(ad);
		//[100,200,300]
		ad.addFirst(25);
		ad.addLast(75);
		ad.add(3,125);//not possible
		
		System.out.println(ad);
		//[25,100,200,300,75]
		//its an double ended queue means we can add from both side.but not in intermediate.

	}

}
