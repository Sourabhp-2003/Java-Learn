package FanClassOBjectExample;

public class FanApp {
public static void main(String[] args) {
	Fan f1 = new Fan();
	Fan f2 = new Fan();
	
	f1.brand="star";
	f1.color="red";
	f1.cost=250;
	
	System.out.println(f1.brand+" "+f1.color+" "+f1.cost);
	
	f1.blow_air();//KnownNomas Object it has reference like Fan F1 = new FAn();
	f1.rotate();
	
	System.out.println("==============================");
	
	f2.brand="Bajaj";
	f2.color="white";
	f2.cost=350;
	System.out.println(f2.brand+" "+f2.color+" "+f2.cost);
	
	f2.blow_air();
	f2.rotate();
	
	System.out.println("==============================");
	
	Fan f3 = new Fan();
	f3.blow_air();
	f3.rotate();
	//bcz we not initilized value for it.
//	null color null Fan with cost 0 rupees will blow air.
//	null color null Fan with cost 0 rupees will rotate.
	new Fan().rotate();//Ananomas Object.(only one time we can use bcz there is no reference for it.)
}
}
