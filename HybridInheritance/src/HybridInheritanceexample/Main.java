package HybridInheritanceexample;

class Main {
public static void main(String[] args) {
	ScinceBook scinceBook = new ScinceBook();
	scinceBook.title="amit";
	scinceBook.itemid="23";
	scinceBook.page=123;
	scinceBook.read();
	scinceBook.chapter();
	scinceBook.experiment();
	
	System.out.println("====================");
	Magazine magazine = new Magazine();
	magazine.issue="absent";
	magazine.display();
}
}
