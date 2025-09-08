package VariablesExample;

public class ConcatinationExample {
static String firstname = "Rahul";
static String lastname = "Sharma";
static String message = firstname + " " + lastname + " is an Software developer!!";

public static void main(String[] args) {
	
System.out.println(message);

}
}
//by making variables static not required to create an object on class.
//Cannot make a static reference to the non-static field message