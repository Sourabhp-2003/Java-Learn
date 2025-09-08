package com.Methods;
//With Parameter With Return value.
public class Fourth {
public static int add(int a, int b) {
	//int a and int b are parameter(formal parameter). 
	int c = a+b; //a, b and c are local to method
	return c;//return
}
public static void main(String[] args) {
	int x = 10;//local to main.
	int y = 20;//local to main.
	//x and y are actual parameter.
	int res = Fourth.add(x, y);//Parameter //res also local to main.
	System.out.println(res);
}
}
//any variable local to main method or any method is called local variables.
//local variable will get memory inside the stack section and inside activation record.
//Memory will be allocated to local variable when method is called and executed.