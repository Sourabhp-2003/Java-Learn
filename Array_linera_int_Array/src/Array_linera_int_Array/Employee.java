package Array_linera_int_Array;
//these are 1 D Arrays. 
import java.util.Scanner;
//Premitive array will store the values.
public class Employee {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of employees:");
		int n = sc.nextInt();
		int [] arr = new int[n];
		for (int i=0;i<=arr.length-1;i++) {
			System.out.println("Enter the salary of each employee:"+i);
			//arr[i]= {sc.nextInt(),sc.nextInt()};
			arr[i]=sc.nextInt();	
		}
		System.out.println("the employee salary +1000 bonus is given by:");
		System.out.print("[");
		//using enhanced for loop or for each loop
		//for(int i:arr){
		//logic to print and whatever.
	//}
		for (int i=0;i<=arr.length-1;i++) {//Accessing array.
			System.out.print((arr[i]+1000)+" ");
			if(i!=arr.length-1) {
				System.out.print(", ");
			}	
		}
		System.out.print("]");
	}
}
