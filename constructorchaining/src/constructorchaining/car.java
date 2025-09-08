package constructorchaining;

public class car extends Vehicle {
	String model;

	public car(String model) {//child constructor.
		super(4);//calling explicitly.
		this.model = model;
		System.out.println(model+" car moving.");
	}
	
	

}
