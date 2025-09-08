package com.constructor;

public class studentapp {
public static void main(String[] args) {
	//Student s = new Student();it will give error bcz i am calling default constructor. 
	student s = new student(25,"Akash",85);
//	s.sleep();
	s.sleep();
	
	student s1 = new student();
	s1.sleep();
	
	student s2 = new student("Mahesh",80);
	s2.sleep();
}
}

//without calling a constructor we cant create a object.
//if constructor present call and create a obj. if not there compiler will add default constructor.