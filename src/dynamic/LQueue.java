package dynamic;

public class LQueue<T> {
	T arr[];
	int front,rear;
	public LQueue() {
		arr=(T[])new Object[3];
		front=rear=-1;
	}
	public LQueue(int size)
	{
		arr=(T[])new Object[size];
		front=rear=-1;
		
	}
	public boolean isEmpty() {
		return front==-1;
		
	}
	public boolean isFull(){
		return rear==arr.length-1;
	}
	
	public void enQueue(T data) {
		if(!isFull()) {
			if(front==-1)
				front=0;
			arr[++rear]=data;
		}
		else {
			System.out.println("Queue is full");
		}
	}
	
	public T deQueue() {
		T data=null;
		if(!isEmpty()) {
			data=arr[front];
			if(front==rear)
				front=rear=-1;
			else
				front++;
			
		}
		return data;
	}
	
	public void display() {
		if(isEmpty()) {
			System.out.println("Queue is Empty");
			return;
		}
		System.out.println("");
		for(int i=front;i<=rear;i++) {
			System.out.print(arr[i]+" ");
			
		}
		System.out.println("");
		
	}
}

