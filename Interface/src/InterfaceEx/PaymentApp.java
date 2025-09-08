package InterfaceEx;

public class PaymentApp {
public static void main(String[] args) {
	CreaditCard Cc = new CreaditCard();
	UPI u = new UPI();
	Cc.payment();//payment succsfull through CreditCard
	u.payment();//payment succsfull through UPI

}
}
