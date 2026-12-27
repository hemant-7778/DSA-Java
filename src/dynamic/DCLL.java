package dynamic;

public class DCLL {
	DCNode head;
	public DCLL() {
		head=null;
	}
	
	public void addFront(int d) {
		DCNode d1=new DCNode(d);
		if(head==null) {
			head=d1;
			head.prev=head;
			head.next=head;
			return;
		}
		d1.prev=head.prev;
		head.prev=d1;
		d1.prev.next=d1;
		d1.next=head;
		head=d1;
		return;
		
	}
	public void addEnd(int d) {
		DCNode d1=new DCNode(d);
		if(head==null) {
			head=d1;
			head.prev=head;
			head.next=head;
			return;
		}
		d1.prev=head.prev;
		head.prev.next=d1;
		d1.next=head;
		head.prev=d1;
		d1=head;
		
		
	}
	public boolean contains(int d) {
		if(head==null) {
			return false;
		}
		if(head.data==d) {
			return true;
		}
		DCNode temp;
		for(temp=head;temp.next!=head;temp=temp.next) {
			if(temp.data==d) {
			return true;
		}
		}
		if(temp.data==d)
			return true;
		return false;
	}
	
	 public void print() {
		 DCNode temp=head;
		 while(temp.next!=head) {
			 System.out.println(temp.data+" ");
			 temp=temp.next;
			 }
		 if(temp.next==head) {
			 System.out.println(temp.data+" ");
		 }
	 }
}
