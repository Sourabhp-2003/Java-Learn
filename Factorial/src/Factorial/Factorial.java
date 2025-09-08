package Factorial;

import java.util.Scanner;

public class Factorial {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the value of n:");
	int n = sc.nextInt();
	Main main = new Main();
	int res = main.facto(n);
	System.out.println("the factorial of number "+n+" is: " +res);
}
}

 class Main{
	 int facto(int n) {
		
		 int fact = 1;
		 for (int i=1;i<=n;i++) {
			 fact = fact*i;
		 }
		 return fact;
	 }
	
	 
	
}