package demo;

import java.util.Scanner;

public class Stack{
	int top;
	int arr[];
	public Stack() {
		top=-1;
		arr=new int[3];
	}
	public Stack(int size)
	{
		top=-1;
		arr=new int[size];
	}
	
	public int[] resize() {
		int newArray[]=new int[arr.length*2];
		for(int i=0;i<arr.length;i++) {
			newArray[i]=arr[i];
		
		}
		return newArray;
	}
	
	public boolean isFull() {
		return top==arr.length-1;
	}
	
	public boolean isEmpty() {
		return top==-1;
	}
	
	public void push(int data) {
		if(isFull()) {
			arr=resize();
			System.out.println("Stack size increase "+arr.length);
		}
		
			arr[++top]=data;
			
	}
	
	public int pop() {
		int data=-99999;
		if(!isEmpty()) {
			data=arr[top--];
		}
		else{
			System.out.println("Stack is Empty");
		}
		return data;
	}
	
	public void display() {
		for(int i=top;i>=0;i--) {
			System.out.println(arr[i]);
		}
	}
	
	public static void main(String args[]) {
		Stack s1=new Stack(2);
		Scanner sc=new Scanner(System.in);
		int ch;
		do {
			ch=sc.nextInt();
			int data;
			System.out.println("\t1. Push");
			System.out.println("\t2. Pop");
			System.out.println("\t3. Display");
			System.out.println("\t0. Exit");
			System.out.println("Enter your choise:");
			switch(ch) {
			case 1:System.out.println("Enter Data:");
				data=sc.nextInt();
					s1.push(data);
					s1.display();
					break;
			case 2:System.out.println("data deleted"+s1.pop());
			s1.display();
			break;
			case 3:s1.display();
			}
		}while(ch==0);

		
	}
}

