package String;

import java.util.Scanner;

public class Vowel {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter String:");
	String s=sc.nextLine();
	int vcount=0;
	for(int i=0;i<=s.length()-1;i++) {
		char ch = Character.toLowerCase(s.charAt(i));
		if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
			vcount++;
		}
	}
	System.out.println("Entered String:"+s);
	System.out.println("Vowels are:"+vcount);
}
}

//Hello Java
//Entered String:Hello Java
//Vowels are:4