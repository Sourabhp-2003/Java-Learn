package ControlConstuct;

public class Example {
public static void main(String[] args) {
	int  n = 123456789;
	int rev = 0;
	int sum = 0;
	while(n != 0) {
		int last = n % 10;
		rev = rev *10+last;
		sum = sum+last;
		n = n /10;
	}
	System.out.println("reversed number: "+rev);
	System.out.println("sum of number: "+sum);
}
}
