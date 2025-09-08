package com.Methods;

public class CalculatorApplication {

	public static void Welcomemessage() {
		String message = "Welcome User";
		System.out.println(message);
	}
	public static void Addition(int a, int b) {
		System.out.println("Performing Addition");
		int result = a+b;
		System.out.println("Addtion result is : " + result);
	}
	public static int multiplication(int x, int y) {
		System.out.println("Performing Multiplication");
		int result = x * y;
		return result;
	}
	public static float division(int m, int n) {
		System.out.println("performing division");
		             int result = m / n;
		             return result;
	}
	public static void main(String[] args) {
		Welcomemessage();
		Addition(100, 200);
		int x = 10;
		int y = 2;		
		int res = multiplication(x, y);
		System.out.println("Multiplication result is: "+res);
		float Quotient = division(100, 80);
		System.out.println("Division result is: "+Quotient);
	}
}
