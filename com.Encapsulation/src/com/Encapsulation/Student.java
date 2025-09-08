package com.Encapsulation;

public class Student {
private String name;
private int age;
private int marks;

//setters
public void setName(String a) {
	if (a != " " )
		name=a;
	else
		System.out.println("Invalid:"+a);
}
public void setAge(int b) {
	if (b > 18 && b < 40)
		age = b;
	else
		System.out.println("You are not eligible for Admision.");
	
}
public void setMarks(int m) {
	if (marks >= 35)
		marks = m;
	else
		System.out.println("Marks are not eligible.");
}
//Getters
public String getName() {
	return name;
}
public int getAge() {
	return age;
}
public int getMarks() {
	return marks;
}
}
