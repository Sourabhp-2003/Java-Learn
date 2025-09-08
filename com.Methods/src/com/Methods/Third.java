package com.Methods;
//Without Parameter With Return value.

public class Third {
	public static int add() {
		int a = 10;
		int b = 10;
		int c = a+b;//a, b and c are local to method
		return c;//return
		
	}
	public static void main(String[] args) {
		int res = Third.add();//without Parameter//res local to main method.
		System.out.println(res);
		
	}
}
//any variable local to main method or any method is called local variables.
//local variable will get memory inside the stack section and inside activation record.   
//Memory will be allocated to local variable when method is called and executed.
