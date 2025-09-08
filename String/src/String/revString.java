package String;

import java.util.Scanner;
//without using reverse memthod.
public class revString {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter:");
	String s=sc.nextLine();
	String rev="";
	for (int i=s.length()-1;i>=0;i--) {
		rev += s.charAt(i);
	}
	System.out.println("Reversed string: " + rev);
	sc.close();
}

}
