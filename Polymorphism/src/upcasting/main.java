package upcasting;

public class main {
public static void main(String[] args) {
//	car c = new car();
//	c.drive();
	
//	Vehicle ve = new Vehicle();
//	ve.drive();
	
	 Vehicle v = new car();//upcasting
	v.drive();
	
//	car c = (car) new Vehicle();
//	c.drive();//Error: java.lang.ClassCastException
}

}
