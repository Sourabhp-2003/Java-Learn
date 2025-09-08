package ControlConstuct;

public class ContinueJump {
public static void main(String[] args) {
	for (int item = 1; item <=10; item++) {
		if(item == 7) {
			System.out.println("item "+item+" is found so skipped the "+item);
			continue;//skip the value and continue the loop.
		}
		System.out.println("item is searching "+item);
	}
}
}
