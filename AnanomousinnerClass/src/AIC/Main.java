package AIC;

public class Main {
public static void main(String[] args) {
	Sample s = new Sample() {//Ananomous inner class or object or type.
		@Override
		void greet() {
			System.out.println("Hello students");
		}
		
	};
	s.greet();//Hello students
}
}
