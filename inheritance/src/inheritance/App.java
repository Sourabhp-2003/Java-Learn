package inheritance;

public class App {
public static void main(String[] args) {
	Student s = new Student();
	s.doWork();
	
	Teacher t = new Teacher();
	t.doWork();
	t.ate();
	System.out.println(s.name);
	System.out.println(s.age);
	System.out.println(t.t_name);
	System.out.println(t.name);
	System.out.println(t.age);
}
}
