package com.constructor;
//constructor is a specialised setter which has the same name of the class name without any return type(like... void ,int etc..).

public class student {
	//instance variables.
int rollno;//make static means static variables.
String name;
int marks;

void sleep() {
	System.out.println(rollno+" roll number "+name+" is got a "+marks+" marks.");
}

//public student(int a, String b, int c) {//wriring constructor with parameter and calling zero parameter constructor will give error.
//	rollno = a;
//	name = b;
//	marks = c;

public student(int a, String b, int c) {//constructor1
	rollno = a;
	name = b;
	marks = c;
}

public student() {//constructor2
	rollno = 15;
	name = "Soumya";
	marks = 99;
}

public student( String name, int marks) {//constructor3 with only 2 local variables.
	
	this.name = name;//without this keyword we call it as showding problem. 
	this.marks = marks;
}

/*having a multiple constructor in same
class with difference in signiture is 
called constructor overloading.*/
}

