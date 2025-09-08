package com.Methods;
//With Parameter Without Return value.

public class Second {
public static void add(int a,int b) {
	int c = a+b;
	System.out.println(c);//without return
}
public static void main(String[] args) {
	int x = 10;
	int y = 20;
	Second.add(x, y);//with parameter
}
}
