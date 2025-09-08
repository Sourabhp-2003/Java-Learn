package Array_linera_int_Array;

import java.util.Scanner;

public class Example {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number of Array:");
int[] numbers=new int[sc.nextInt()];

System.out.println("Enter the numbers to be stored and summed:");
for (int i=0;i<=numbers.length-1;i++) {
	numbers[i]=sc.nextInt();
	}

int sum=0;
for(int num: numbers) {//for each loop
	sum +=num;
	
}
System.out.println("Sum:"+sum);
	}

}
