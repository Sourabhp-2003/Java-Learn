 package String;

public class Mutable_ImmutableStrings {
public static void main(String[] args) {
	System.out.println("Immutable Strings Are:");
	String s = "Ramu";
	System.out.println(s);
	s.concat("Shamu");
	System.out.println(s);
	System.out.println("===============================");
	System.out.println("Mutable Strings using StringBuffer Are:");
StringBuffer sb = new StringBuffer("Ramu");
System.out.println(sb);
sb.append(" shamu");
System.out.println(sb);
System.out.println("===============================");
System.out.println("Mutable Strings using StringBuilder Are:");

StringBuilder sbd= new StringBuilder("Raja");
System.out.println(sbd);
sbd.append(" Raama");
System.out.println(sbd);

System.out.println("==============================");
StringBuffer sb1 = new StringBuffer();
System.out.println(sb1.capacity());//16
sb1.append("Omkar is living in Room");
System.out.println(sb1.capacity());//34(16*2+2)
sb1.append("I Love Pubg in india bcz now its Banned");
System.out.println(sb1.capacity());//70(34*2+2)

System.out.println("==============================");
StringBuilder sl = new StringBuilder();
System.out.println(sl.capacity());//16
sl.append("Omkar is living in Room");
System.out.println(sl.capacity());//34(16*2+2)
sl.append("I Love Pubg in india bcz now its Banned");
System.out.println(sl.capacity());//70(34*2+2)



	
	
	
}
}
