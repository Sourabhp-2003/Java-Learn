package LE;

public class SampleApp {
public static void main(String[] args) {
	Sample s = () -> System.out.println("Greeting");
	s.greet();//Greeting
}
}
