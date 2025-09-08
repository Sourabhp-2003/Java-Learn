package String;

import java.util.Scanner;

public class Example {
public static void main(String[] args) {
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter a String:");
	String str=scan.nextLine();
	for(int i=0;i<=str.length()-1;i++) {
		System.out.println(str.charAt(i));
	}
	System.out.println("===============================");
	System.out.println(str.toUpperCase());
	System.out.println(str.toLowerCase());
}
}
