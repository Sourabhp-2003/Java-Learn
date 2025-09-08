package finalkey;
//final keyword:= used to stop the inheritance and to know the hirarchey.
public class FinalKeyword {
final static int a=20;//final variable.

static void display() {
	System.out.println("a:"+a);
	
}

public static void main(String[] args) {
	 //a = 40;
	FinalKeyword.display();
	//System.out.println("A:"+a);//at finalkey/finalkey.FinalKeyword.main(FinalKeyword.java:12)
}
}
