package innerclass;
/*we have 4 inner classes like instance, static , ananomous & local inner classes inside method*/
public class Demo {
	int x;
 class Demo1 {
	 int y;
 }
 
 static class Demo2 {
	 int z;
 }
 
 void display() {
	class Demo3 {//local inner class.
		 int a;
	 }
	Demo3 d3 = new Demo3();
	d3.a=40;
	System.out.println(d3.a);
 }
}
