package staticExample;

public class studentApp {
public static void main(String[] args) {
Student st1 = new Student();
st1.name = "Sourabh";
st1.age = 25;
st1.fees = 25000;
st1.learn();

Student st2 = new Student();
st2.name = "vinay";
st2.age = 20;

st2.learn();

Student st3 = new Student();
st3.name = "Kavya";
st3.age = 21;

st3.learn();

Student st4 = new Student();
st4.name = "Deepak";
st4.age = 26;

st4.learn();

}
}