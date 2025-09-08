package com.Encapsulation;
//Encapsulation:= Giving controlled access to the important aspect of an object.
public class Book {
private int pageNo;

//Setter
void setPageNo(int a) {
	if (a > 0) 
		pageNo=a;
		else
			System.out.println("Invalid number for page: "+a);	
}

//Getter
int getPageNo() {
	return pageNo;
}
}
