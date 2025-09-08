package POLYMORPHISM;

public class Main {
	public static void main(String[] args) {
		//Fifth time: by making college method static.
		College.permit(new PhysicsTeacher());
		System.out.println("=============================");
		College.permit(new ChemistryTeacher());
		System.out.println("=============================");
		College.permit(new BiologyTeacher());

		
		
			
//fourth time:
//College clg = new College();
//clg.permit(new PhysicsTeacher());
//System.out.println("=============================");
//clg.permit(new ChemistryTeacher());
//System.out.println("=============================");
//clg.permit(new BiologyTeacher());


//third time:
//clg.permit(PT);
//System.out.println("=============================");
//clg.permit(CT);
//System.out.println("=============================");
//clg.permit(BT);

//second time:
//Teacher ref;
//
//ref=PT;
//ref.doexp();
//ref.takeAttendence();
//ref.teach();
//
//System.out.println("=============================");
//
//ref=CT;
//ref.doexp();
//ref.takeAttendence();
//ref.teach();
//
//System.out.println("=============================");
//
//ref=BT;
//ref.doexp();
//ref.takeAttendence();
//ref.teach();



//First time:
//PT.takeAttendence();
//PT.doexp();
//PT.teach();
//
//CT.takeAttendence();
//CT.doexp();
//CT.teach();
//
//BT.takeAttendence();
//BT.doexp();
//BT.teach();
}
}