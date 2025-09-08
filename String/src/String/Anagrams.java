package String;
//Anagram Pgm:=
//1. Instantiate Scanner
//2. Ask for 2 string inputs
//3. collect 2 string inputs
//4. check lengths of both the strings if equal
           //.convert both the strings to lower case
           //.convert both the strings to char Array
           //.sort the arrys
           //.compare both the arrays for equality
           //if both are equal
               //.Announce they are anagram
           //.else
               //.Announce not anagram
//5. if not equal in length announce not anagram


//each character should present in both string.
import java.util.Arrays;
import java.util.Scanner;

public class Anagrams {
public static void main(String[] args) {
	System.out.println("enter:");
	Scanner sc = new Scanner(System.in);
	
	String first=sc.nextLine();
	String Second=sc.nextLine();
	//check length also.
	if (first.length()!=Second.length()) {
		System.out.println("Not Anagrams...");
	}
	else {
	first=first.toLowerCase();
	Second=Second.toLowerCase();
	}
  char[] fchar = first.toCharArray();
  char[] schar = Second.toCharArray();
  
  Arrays.sort(schar);
  Arrays.sort(fchar);
  
  boolean areanagram = Arrays.equals(schar, fchar);
  System.out.println(areanagram);
  
  //To Replace:
	//System.out.println(first.replaceAll(first, Second));

}
}

//Triangle
//integral
//true
