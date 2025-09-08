package hiding;

public class Main2 {
public static void main(String[] args) {
	
	Demo d;
	d = Demo2();
	d.read();//Demo is a parent output.
	
	
	
	//Demo2 d2 = (Demo2) new Demo();//explicitly calling parent type giving to child as making parent as child..
//	parent = child => parent output
//	parent = parent => parent output
//	child = child => child output
	
	Demo2 d2 = new Demo2();
	d2.read();//demo
	// override Demo2 this is output override method in child class so whenever we call child class the parent overrided method will be hided.
	//d.raad(); cant call specilized one with parent.
	
}

private static Demo Demo2() {
	// TODO Auto-generated method stub
	return null;
}
}
