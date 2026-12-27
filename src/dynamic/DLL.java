package dynamic;

public class DLL {
	 DNode head;
	 public DLL() {
		 head=null;
	 }
	 public void insert(String data,int pos) {
		 DNode n1=new DNode(data);
		 if(head==null) {
			 head=n1;
			 return;
		 }
		 if (pos==1) {
			 n1.next=head;
			 head.prev=n1;
			 head=n1;
			 return;
		 }
		 DNode temp=head;
		 for(int i=1;i<pos-1 && temp.next!=null;i++) {
			 temp=temp.next;
		 }
		 n1.next=temp.next;
		 if(n1.next!=null) {
			 n1.next.prev=n1;
		 }
		 n1.prev=temp;
		 temp.next=n1;
		 
	
		 }
	 
	 public void delete(String data) {
		 if(head.data.equals(data)) {
			 head.next.prev=head;
			 head=head.next;
			 return;
		 }
		 DNode temp=head;
		 while(temp!=null && temp.next!=null) {
			 if(temp.next.data.equals(data)) {
				 temp.next=temp.next.next;
				 if(temp.next!=null) {
					 temp.next.prev=temp;
				 }
			 }
			 else {
				 temp=temp.next;
			 }
		 }
	 }
	 public void print() {
		 DNode temp=head;
		 while(temp!=null) {
			 System.out.print(temp.data+"->");
			 temp=temp.next;
		 }
		
	 }
	 public void printRev() {
		 DNode temp;
		 for(temp=head;temp.next!=null;temp=temp.next);
		 while(temp!=null) {
			 System.out.print(temp.data+"->");
			 temp=temp.prev;
		 }
	 }

}
