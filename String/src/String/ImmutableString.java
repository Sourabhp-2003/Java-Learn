package String;
//In String 2 Types
//1.Mutable:= Can be Created by using StringBuilder And StringBuffer.
//2.Immutable:= Created by using String.
//Immutable Strings Can't be Altered once created.
//mutable Strings can Be Altered once Created.
public class ImmutableString {
public static void main(String[] args) {
	String s1="Raju";/*store in StringPool and
	 when we concatenate raw string also created in
	  String pool.*/
	String s2="Raju";
	String str1=new String("Raju");/*by using new Keyword and if we 
	create by using reference also store it in outside string pool.*/
	String str2=new String("Raju");

//Immutable Strings Are created inside String pool(Duplictes are Not Allowed).

	if (s1==s2) {// equlas operator it will compare references of 2 Strings.
		System.out.println("Strings Are Equals..");// Output:Strings Are Equals..
	}
	else {
		System.out.println("Strings Are Not Equals..");

	}
	System.out.println("=======================================");
	if (s1.equals(s2)) {//equals method will compare the containts or value.of 2 Strings.
		System.out.println("Strings Are Equals..");//Output: Strings Are Equals..
	}
	else {
		System.out.println("Strings Are Not Equals..");
	}
	System.out.println("#####################################");

	
	//Immutable Strings Are created outside String pool(Duplictes are Allowed).
	if (str1==str2) {
		System.out.println("Strings Are Equals..");
	}
	else {
		System.out.println("Strings Are Not Equals..");//Output: Strings Are Not Equals..

	}
	System.out.println("=======================================");
	if (str1.equals(str2)) {
		System.out.println("Strings Are Equals..");//Output: Strings Are Equals..
	}
	else {
		System.out.println("Strings Are Not Equals..");

	}
}
}

//OutPut:
//Strings Are Equals..
//=======================================
//Strings Are Equals..
//#####################################
//Strings Are Not Equals..
//=======================================
//Strings Are Equals..