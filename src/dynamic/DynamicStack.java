package dynamic;

public class DynamicStack {
	SLL top;
	public DynamicStack() {
		top=new SLL();
	}
	public void push(employee data) {
		top.addFront(data);
	}
	public employee pop() {
		return top.deleteFront();
		}
	public void display() {
		top.display();
	}
}
