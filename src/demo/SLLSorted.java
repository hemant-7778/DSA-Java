package demo;
public class SLLSorted {
     SNode head;

    public SLLSorted() {
        head = null;
    }
    
    public void add(int data) {
    	SNode newnode = new SNode(data);
    	SNode temp = head;
    	if(head == null) {
    		head = newnode;
    	}
    
    	if(newnode.data < head.data) {
    		newnode.next = head;
    		head = newnode;
    		return;
    	}
    	
    	while(temp!=null && temp.data < newnode.data) {
    		//if there are no more elements 
    		if(temp.next == null) {
    			temp.next = newnode;
    			return;
    		}
    		
    		if(temp.next.data >= newnode.data) {
    			newnode.next = temp.next;
    			temp.next = newnode;
    			return;
    		}
    		temp = temp.next;
    	}
    	
    }
    
    public void deleteDuplicate() {
    	SNode temp = head;
    	while(temp!=null && temp.next!=null) {
    		while(temp.next!=null && temp.data == temp.next.data) {
    			temp.next = temp.next.next;
    		}
    		
    		temp=temp.next;
    	}
    }
    
    public String toString() {
        if (head == null) {
            return "Linked List is empty";
        }
        SNode temp = head;
//        String s = "[ ";
        System.out.print("[ ");
        while (temp != null) {
            if (temp.next == null) {
//                s = s + temp.data;
            	System.out.print(temp.data);
                break;
            }
//            s = s + temp.data + ",";
            System.out.print(temp.data + ",");
            temp = temp.next;
        }
//        s = s + " ]";
        System.out.print(" ]");
        return "";
    }
    
    public static void main(String args[]) {
    	SLLSorted sll = new SLLSorted();
    	sll.add(2);
    	sll.add(1);
    	sll.add(10);
    	sll.add(3);
    	sll.add(2);
    	sll.add(1);
    	sll.add(3);
    	System.out.println(sll);
    	sll.deleteDuplicate();
    	System.out.println(sll);
    	
    }
}
