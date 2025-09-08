package String;

public class String_Manipulation {
public static void main(String[] args) {
	String s="KodNest";
	System.out.println(s);
	System.out.println(s.concat(" Tech"));
	System.out.println(s.indent(2));//identatioon
	System.out.println(s.charAt(5));//s
	System.out.println(s.toLowerCase());
	System.out.println(s.toUpperCase());
	System.out.println(s.indexOf("d"));//2
	System.out.println(s.length());
	System.out.println(s.substring(2));
	System.out.println(s.substring(2, 5));
	System.out.println(s.contains("Nest"));//true
}
}
