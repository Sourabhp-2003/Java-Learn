package StackDs;

public class stack {
private int arr[];
int size;
private int top=-1;
public stack(int size) {
	this.size=size;
	arr=new int[size];
}

public void push(int ele) {
	if (top==size-1) {
		System.out.println("Stack is full");
	}
	else {
		top++;
		arr[top]=ele;
	}
}

public void pop() {
		if (top==-1) {
			System.out.println("stack is Empty");
		}
		
		else {
		System.out.println("deleted: "+arr[top]);
		--top;
		}
			}
		
public void display() {
	for(int i=top;i>=0;i--) {
		System.out.println("Top:"+arr[i]);
}
}	
}


