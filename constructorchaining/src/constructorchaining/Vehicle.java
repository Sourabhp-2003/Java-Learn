package constructorchaining;
/*constructor chaining: means child 
 * constructor will call "explicitly" parent  
 * constructon present in another class by
 *  using super() keyword and if present
 *  in same class then we use this() Keyword.*/
public class Vehicle {
int wheels;

public Vehicle(int wheels) {//parent constructor
	this.wheels = wheels;
	System.out.println("Vehicle will move with "+wheels+" wheels.");
}
}
