package demo;

public class SLL implements List{
	SNode head;
	public SLL() {
		head=null;
	}
	
	public void addFront(int data) {
		SNode n1=new SNode(data);
		if(head==null) {
			head=n1;
			return;
		}
		else {
			n1.next=head;
			head=n1;
		}
	
	}


	public void addLast(int data) {
		SNode n1=new SNode(data);
		if(head==null) {
			head=n1;
		}
		else{
			SNode temp=head;
			while(temp.next!=null) {
				temp=temp.next;
			}
			temp.next=n1;
		}
		
	}
	
	public String toString() {
		SNode temp=head;
		String str="[";
		while(temp!=null) {
		if(temp.next==null) {
			str=str+temp.data;
		}
		else {
		str=str+temp.data+",";
		}
		temp=temp.next;
		}
		str=str+"]";
		return str;
		
	}

	public void insert(int data,int pos) {
		SNode n1 =new SNode(data);
		if(head==null||pos==1) {
			n1.next=head;
			head=n1;
		}
		SNode temp=head;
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
	public int deleteFront() {
		if(head==null)
		{
			return 0;
		}
		else {
			SNode del;
			del=head;
			head=head.next;
			del=null;
		}
		return 0;
		
		
	}

	
	public int deleteLast() {
		int data=0;
		if(head==null) {
			return 0;
		}
		if(head.next==null) {
			data=head.data;
			head=null;
			return data;
			
		}
			SNode temp;
			temp=head;
			while(temp.next.next!=null) {
				temp=temp.next;
			}
			data=temp.next.data;
			temp.next=null;
			
		return data;
	}
	
	public void delete(int key) {
		if(head==null) {
			return;
		}
//		if (head==null||pos==1) {
//			head=head.next;
//			return;
//		}
//		SNode temp=head;
//		for(int i=0;i<pos-1;i++) {
//			temp=temp.next;
//		}
//		SNode d=temp.next;
//		temp.next=temp.next.next;
//		d=null;
		
		if(head.data==key) {
			head=head.next;
		}
		SNode temp=head;
		while(temp!=null&&temp.next!=null) {
			while(temp.next!=null && temp.next.data==key) {
				temp.next=temp.next.next;
			}
			temp=temp.next;
		}
			
		
	}
	public void reverse() {
		SNode t1=head,t2=head.next,t3;
		while(t2!=null) {
			t3=t2.next;
			t2.next=t1;
			t1=t2;
			t2=t3;
		}
		head.next=null;
		head=t1;
	}
	
}
