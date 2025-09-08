package constructorchainingusingthis.com.kodnest;
/*constructor chainnig by using this() keyword. 
 * but both constructor present in same class.*/
public class Book {
String title;
String author;
int year;
public Book(String title, String author, int year) {
	super();
	this.title = title;
	this.author = author;
	this.year = year;
	System.out.println("creating book "+this.year+" with " +this.author+" with "+this.title);
}
public Book(String title, String author) {
	this(title, author, 2020);//calling main constructor with passing one parameter.
}
public Book() {
	this("unknown title","unknown author");//calling 2 parametrized constructor with two parameter.
}


}
