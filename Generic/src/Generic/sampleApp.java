package Generic;

public class sampleApp {
	public static void main(String[] args) {
 Sample<Integer> s = new Sample<Integer>();
 s.setData(10);
 System.out.println(s.getData());
 
 Sample<String> s1 = new Sample<String>();
 s1.setData("Raja");
 System.out.println(s1.getData());
 
 
 Sample<Student> s2 = new Sample<Student>();
 s2.setData(new Student());
 System.out.println(s2.getData().name);
	}

}
