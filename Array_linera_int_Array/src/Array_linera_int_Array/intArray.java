package Array_linera_int_Array;
//thse are 1 D arrays.
import java.util.Scanner;

public class intArray {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number of student:");
	int n = sc.nextInt();
	int [] arr = new int[n];
	
	//using enhanced for loop or for each loop
	//for(int i:arr){
	//logic to print and whatever.
//}
	for (int i=0;i<=arr.length-1;i++) {
		System.out.println("Enter the marks of student:"+i);
		arr[i]=sc.nextInt();	
	}
	System.out.println("the stored array is:");
	System.out.print("[");
	for (int i=0;i<=arr.length-1;i++) {//Accessing array.
		System.out.print(arr[i]+" ");
		if(i!=arr.length-1) {
			System.out.print(", ");
		}	
	}
	System.out.print("]");
}
}
