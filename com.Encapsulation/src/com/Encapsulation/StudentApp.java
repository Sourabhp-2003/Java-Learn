package com.Encapsulation;

public class StudentApp {
public static void main(String[] args) {
	Student st = new Student();
	st.setName(" ");
	String s = st.getName();
	
	st.setAge(-12);
	int aa = st.getAge();
	
	st.setMarks(-15);
	int ma = st.getMarks();
	
	System.out.println("Name:"+s+" "+" Age: "+aa+" "+" Marks: "+ma);
}
}
