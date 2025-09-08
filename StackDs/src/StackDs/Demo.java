package StackDs;

public class Demo {
public static void main(String[] args) {
	stack s=new stack(5);
	s.push(100);
	s.push(200);
	s.push(300);
	s.push(400);
	s.push(500);
//	s.push("ramu");//change it to string.
//	s.push(600);//Stack is full
//	s.push(700);//Stack is full
	s.display();
	s.pop();
	s.display();
	s.pop();
	s.display();
}
}

//output:=
//Top:500
//Top:400
//Top:300
//Top:200
//Top:100
//deleted: 500
//Top:400
//Top:300
//Top:200
//Top:100
//deleted: 400
//Top:300
//Top:200
//Top:100

