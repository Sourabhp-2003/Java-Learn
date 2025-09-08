package AIC;

public class MainInterfaceClass {

	public static void main(String[] args) {
		Demo d = new Demo() {//Ananomous inner class or object or type.

			@Override
			public void teach() {
				System.out.println("Hi friends");
			}
			
		};
		d.teach();//Hi friends

	}

}
