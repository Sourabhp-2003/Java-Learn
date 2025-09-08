package innerclass;

import innerclass.Demo.Demo1;

public class ClassApp {
public static void main(String[] args) {
	Demo d = new Demo();
	d.x=10;
	System.out.println(d.x);
	
	Demo1 d1 = d.new Demo1();
	d1.y=20;
	System.out.println(d1.y);
	
	Demo.Demo2 d2 = new Demo.Demo2();//by class access due to static
	d2.z=30;
	System.out.println(d2.z);
	
	
	d.display();
	
}
}

//10
//20
//30
//40