package demo;

public class myStack<T>{
	int top;
	T arr[];
	@SuppressWarnings("unchecked")
	public myStack() {
		top=-1;
		arr=(T[]) new Object[3];
	}
	public myStack(int size)
	{
		top=-1;
		arr=(T[]) new Object[size];
	}
	
	
	
	public boolean isFull() {
		return top==arr.length-1;
	}
	
	public boolean isEmpty() {
		return top==-1;
	}
	
	public void push(T data) {
		if(isFull()) {
			arr[++top]=data;
			
		}
		else {
		System.out.println("Stack");
		}
			
			
	}
	
	public T pop() {
		T data;
		if(isEmpty()) {
			
			System.out.println("Stack is Empty");
		}
		
		return data=arr[top--];
		
		
	}
	
	public void display() {
		for(int i=top;i>=0;i--) {
			System.out.println(arr[i]);
		}
	}
}
