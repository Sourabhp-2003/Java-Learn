package InterfaceEx;

public interface Example {
//we can have main method also in this.
//we cant make main method as final in interface(due to overridden) but we can make it final in class.
	public static void main(String[] args) {
		System.out.println("Main method is also present from jdk 1.8");
	}
int a=10;//public static final int a;
//a=20;=>not allowed.
public void disp0();//cant make public in interface.
//JDK 1.8 Features are here: private, static, default
default void disp1() {
	//body
}
static void disp2() {
	//body
}

private void disp3() {
	//body
}
}
