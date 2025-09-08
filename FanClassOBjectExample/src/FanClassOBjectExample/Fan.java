package FanClassOBjectExample;

public class Fan {
String color;
int cost;
String brand;

void rotate() {
	System.out.println(color+" color "+brand+" Fan with cost "+cost+" rupees will rotate.");
	
}

void blow_air() {//bcz behaviour doesnot write in static.
	System.out.println(color+" color "+brand+" Fan with cost "+cost+" rupees will blow air.");
}
}
