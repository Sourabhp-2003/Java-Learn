package staticExample;

public class Demo {
static int a;
static int b;

static {
	a = 100;
	b = 200;
}

public static void display1() {
	System.out.println(a);
	System.out.println(b);
}
	
	int x;
	int y;
	
	{
		x = 10;
		y = 20;
		a = 99;//static variable
		b = 999;//static variable
	}
	
	public void display2() {
		System.out.println(x);
		System.out.println(y);
		System.out.println(a);
		System.out.println(b);
	}
	
	

}
