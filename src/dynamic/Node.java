package dynamic;
class employee{
	int id;
	String name;
	public employee() {
		
	}
	public employee(int id, String name) {
		this.id=id;
		this.name=name;
	}
	
	public String toString() {
		return ""+id+" "+name;
	}
}
public class Node {
	employee data;
	Node next;
	public Node() {
		data=new employee();
		next=null;
	}
	public Node(employee d) {
		data=d;
		next=null;
	}
}
