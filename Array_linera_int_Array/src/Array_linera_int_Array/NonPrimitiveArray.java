package Array_linera_int_Array;

import java.util.Scanner;
//non-primitive array will store the addresses.
public class NonPrimitiveArray {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Car to be created:");
	Car arr[] = new Car[sc.nextInt()];//for non Primitive array to store the object.

	for (int i=0; i<= arr.length-1; i++) {
		System.out.println("Creating car "+i+ " Object.");
		arr[i]=new Car();
		System.out.println("Enter the cost and Price for car "+i);
		//arr[i]=new Car(sc.next(),sc.nextInt()); whenever we will use Constructor.
		arr[i].brand=sc.next();
		arr[i].cost=sc.nextInt();
	}
	
	System.out.println("Car array Contains:");
	System.out.print("[");
	for (int i=0;i<=arr.length-1;i++) {
		System.out.print(arr[i].brand+" | "+ arr[i].cost);
		if (i!=arr.length-1)
		System.out.print(" || ");
	}
	System.out.print("]");
}
}
