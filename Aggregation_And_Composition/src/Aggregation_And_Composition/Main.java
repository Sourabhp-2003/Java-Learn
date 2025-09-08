package Aggregation_And_Composition;

public class Main {
public static void main(String[] args) {
	Mobile m = new Mobile("Apple");
	m.Start();
	System.out.println(m.brand);//composition
	System.out.println(m.os.version);//composition
	m.os.operate();//Composition
	
	
	
	Charger ch = new Charger("Mi");//Agregation object
	  m.ref= ch ;//giving adress of charger object to mobile.
	//calling Agrregation object method and variables.
	 System.out.println(m.ref.color);
	 m.ref.charge();
	 
	 m = null;//reference removed.
	 m.ref.charge();//java.lang.NullPointerException
 ch.charge();//it will charge mobile
//	 ch = null;
//	 ch.charge();//java.lang.NullPointerException
}
}
