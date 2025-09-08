package hiding;

public class Child extends Parent {
	public static void greet() {
		System.out.println("hello world");
	}
	
	@Override
	void greeting() {
		System.out.println("child");
	}
}
//there is no method overriding in static method.if we call by parent ref parent method will be executed or child ref to child method.