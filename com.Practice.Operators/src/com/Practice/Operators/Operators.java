package com.Practice.Operators;

public class Operators {
	int x = 10;
	int y = 20;
//int x;
//int y;
//x = 15;
//y = 10; for this required constuctor.

public static void main(String[] args) {
    Operators obj = new Operators();//create object bcz static method cannot access instance(non-static) variables.or else make a variables static.
    System.out.println("addition: " + (obj.x + obj.y));
    System.out.println("Sub: " + (obj.x - obj.y));
    System.out.println("Mul: " + (obj.x * obj.y));
    System.out.println("Div: " + (obj.x / obj.y));
    System.out.println("Mod: " + (obj.x % obj.y));
}
}