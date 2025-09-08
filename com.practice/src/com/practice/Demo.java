package com.practice;


public class Demo {
public static void main(String[] args) {
	squareSum sq = new squareSum();
	int res = sq.square();
	System.out.println("The sum of square of numbers:"+res);
}
}
class squareSum {
	int square() {
		int sum = 0;
		for (int i=1;i<=20;i++) {
			sum += i*i;
		}
		return sum;
	}
}


