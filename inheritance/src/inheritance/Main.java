package inheritance;

public class Main {
public static void main(String[] args) {
	SuperSeniorManager ssm = new SuperSeniorManager();
	ssm.name="Akash";
	ssm.id=101;
	ssm.Project="CapStone";
	ssm.teamsize=200;
	ssm.ManagerDetails();
	ssm.SeniorManagerDisplay();
	ssm.SuperSeniorManager();
}
}
//multiple inheritance.
//Manager-->SeniorManager-->SuperSeniorManager
//non-private method can access.