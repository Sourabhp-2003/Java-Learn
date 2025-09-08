package POLYMORPHISM;
//create one more class called college to reduce line of code.
public class College {
public static void permit(Teacher ref) {//pass the PT, BT,CT(refrences)
	ref.doexp();
	ref.takeAttendence();
	ref.teach();
	//we achive polymorphism here in this class.
}
}
