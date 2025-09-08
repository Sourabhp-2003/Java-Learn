package com.Encapsulation;

public class BookApp {
public static void main(String[] args) {
	Book book = new Book();
	//book.pageNo=20;
	//System.out.println("The book has "+book.pageNo+" pages.");
book.setPageNo(-30);
int p = book.getPageNo();
System.out.println("The book has "+p+" pages.");

}
}
