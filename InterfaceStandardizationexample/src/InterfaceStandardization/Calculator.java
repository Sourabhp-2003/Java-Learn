package InterfaceStandardization;
//whenever this class is implement with someone given interface it will show methods which are used.automatically to use methods.
public class Calculator implements KodNest_Calculator {

	@Override
	public void add(int a, int b) {
		System.out.println("Addition of A and B is "+ (a+b));
		
	}

	@Override
	public void sub(int a, int b) {
		// TODO Auto-generated method stub
		System.out.println("sub of A and B is" +(a-b));
	}

	@Override
	public void mul(int a, int b) {
		// TODO Auto-generated method stub
		System.out.println("mul of A and B is " +(a*b));
	}

	@Override
	public void div(int a, int b) {
		// TODO Auto-generated method stub
		System.out.println("div of A and B is "+(a/b));
	}

}
