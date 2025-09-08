package TypeCasting;

public class TypeCasting {
public static void main(String[] args) {
	//implicit typecasting
	//automatic process
	int smallNumber = 50;
	double bigNumber = smallNumber; // Implicit Casting
	System.out.println("Big Number: "+ bigNumber); // Output:Big Number: 50.0
	
	//Explicit typecasting
	double bigValue = 123.456;
	int smallValue = (int) bigValue; // Explicit Casting
	System.out.println("Small Value:" + smallValue); // Output: Small Value: 123
}
}
