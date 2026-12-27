package demo;

class Node<T> {
	T data;
	Node<T> next;
	
	public Node() {
		data=null;
		next=null;
	}
	public Node(T d) {
		data=d;
		next=null;
	}
}
public class GeneralizeLL<T> {
	Node<T> head;
	public GeneralizeLL() {
		head=null;
	}
	
	public void addFront(T data) {
		Node<T> n1=new Node<T>(data);
		if(head==null) {
			head=n1;
			return;
		}
		else {
			n1.next=head;
			head=n1;
		}
	
	}
	
	
	public void addLast(T data) {
		Node<T> n1=new Node<T>(data);
		if(head==null) {
			head=n1;
		}
		else{
			Node<T> temp=head;
			while(temp.next!=null) {
				temp=temp.next;
			}
			temp.next=n1;
		}
		
	}
	
	public void insert(T data,int pos) {
		Node<T> n1 =new Node<T>(data);
		if(head==null||pos==1) {
			n1.next=head;
			head=n1;
		}
		Node<T> temp=head;
		for(int i=0;i<pos-1;i++) {
			temp=temp.next;
			if(temp==null) {
				System.out.println("Out of bound");
				return;
			}
			
		}
		n1.next=temp.next;
		temp.next=n1;
	}
	 public String toString() {
	        if (head == null) {
	            return "Linked List is empty";
	        }
	        Node<T> temp = head;
//	        String s = "[ ";
	        System.out.print("[ ");
	        while (temp != null) {
	            if (temp.next == null) {
//	                s = s + temp.data;
	            	System.out.print(temp.data);
	                break;
	            }
//	            s = s + temp.data + ",";
	            System.out.print(temp.data + ",");
	            temp = temp.next;
	        }
//	        s = s + " ]";
	        System.out.print(" ]");
	        return "";
	    }
	 
	 public static void main(String []args) {
		 GeneralizeLL<Object> g1=new GeneralizeLL<>();
		 g1.addLast(30);
		 g1.addFront("Hemant");
		 System.out.println(g1);
	 }
}
