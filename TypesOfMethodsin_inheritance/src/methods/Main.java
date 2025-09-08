package methods;

public class Main {
public static void main(String[] args) {
	manager m = new manager();
	//inherited method.
	m.work();
	//overridden method.//non-final, non-static, non-private
	m.attendmeeting();
	//child-specied method.
	m.condutrivew();
}
}
