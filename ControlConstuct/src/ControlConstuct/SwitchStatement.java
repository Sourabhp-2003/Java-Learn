package ControlConstuct;
//Control Construct conditional Statement.
public class SwitchStatement {
public static void main(String[] args) {
	String day = "Wednesday";
	switch (day) {
	case "Monday":
		System.out.println("First Day");
		break;
	case "TuesDay":
		System.out.println("Second Day");
		break;
	case "Wednesday":
		System.out.println("Third Day");
		break;
	case "Thursday":
		System.out.println("Fourth Day");
		break;
	default:
		System.out.println("Invalid");
		break;//optional
	}
}
}
