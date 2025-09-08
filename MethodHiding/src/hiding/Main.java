package hiding;

public class Main {
public static void main(String[] args) {
//	Parent.greet();//hello
//	
//	Child.greet();//hello world
//	Child c = new Child();
//	c.greeting();//child
	
	Parent c = new Child();//parent type reference.
	//c.greeting();//child  here also we calling parent ref but it will give override mthod.
	c.greet();//hello    here also we calling parent but it will hide override method and give parent one.
	new Child().greet();//hello world   ananomous ref.
	
	
	
	
	
	//whenever we create child and given to parent in static parent ref type will be executed.
//	Parent p = new Child();
//	p.greet();//child bcs static.
	
	
	//whenever we create child and given to parent in non-static  child ref type will be executed due to overridden.
//	Parent p = new Child();
//	p.greeting();//child
}
}
