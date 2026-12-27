package dynamic;

public class DCNode {
	int data;
	DCNode prev;
	DCNode next;
	public DCNode() {
		
	}
	public DCNode(int d) {
		data=d;
		prev=next=null;
	}
}
