package String;

public class Ex {
public static void main(String[] args) {
	String s= "Raju";
	StringBuffer sb = new StringBuffer("Raju");
	System.out.println(s.equals(sb));//false
	
	System.out.println(s.equals(sb.toString()));// true

}
}
