package ControlConstuct;

public class BreakJumpStatement {
public static void main(String[] args) {
	for (int item = 1; item <=10; item++) {
		if(item == 6) {
			System.out.println("item "+item+" is found searching stoped.");
			break;//jumping statement it will stop and come out the control from loop.
		}
		System.out.println("item is in Search"+item);
	}
}
}
