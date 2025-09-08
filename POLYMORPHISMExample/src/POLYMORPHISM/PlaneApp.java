package POLYMORPHISM;

public class PlaneApp {
public static void main(String[] args) {
	Runway.permit(new CargoPlane());
	System.out.println();
	Runway.permit(new PassengerPlane());
}
}
