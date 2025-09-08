package inheritance;
//hirachical inheritance. two are more class inherit one parent class.
public class BankApp {
    public static void main(String[] args) {
        VijayaBank vb = new VijayaBank();
        vb.name = "Vijaya Bank";
        vb.loan = "5 lakh";
        vb.deposite();
        vb.loan_permonth();

        SBIBank sb = new SBIBank();
        sb.name = "SBI Bank";
        sb.time = 2;
        sb.deposite();
        sb.weekend();
    }
}
