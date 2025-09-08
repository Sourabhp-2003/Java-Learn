package FibonacciExample;

public class Fibonacci {
public static void main(String[] args) {
new fibo().series(5);
	}
}

class fibo {
	public void series(int n) {
		int count = 0;
		int a = 0, b =1;
		while(count < n) {
			System.out.println(a);//0,1,1,2,3
			int next = a+b;
			a =b;
			b = next;
			count++;
		}
	}
}
