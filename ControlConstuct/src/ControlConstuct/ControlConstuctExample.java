package ControlConstuct;
//these are conditional Statements in control constructs.
public class ControlConstuctExample {
public static void main(String[] args) {
	int age=15;
	if (age >= 18) {
		System.out.println("Eligible to vote.");
	}
	else if(age < 18 && age > 11) {//we can use multiple else-if.
		System.out.println("almost near make Voter ID");
	}
	else {
		System.out.println("not eligible.");
	}
}
}

