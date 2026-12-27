package Tree;

import java.util.Scanner;

class Node{
	int data;
	Node left,right;
	public Node(int d) {
		data=d;
		left=right=null;
	}
}


public class BST {
	Node root;
	public BST() {
		root=null;
	}
	
	public void addNode(int d) {
		Node n1=new Node(d);
		if(root==null) {
			root=n1;
			System.out.println("Node inserted at root");
			return;
		}
		Node temp=root;
		while(true) {
			if(n1.data<temp.data) {
				if(temp.left==null) {
					temp.left=n1;
					System.out.println("Data inserted at left of"+temp.data);
					break;
				}
				else {
					temp=temp.left;
				}
			}
			else if(n1.data>temp.data) {
				if(temp.right==null) {
					temp.right=n1;
					System.out.println("Data inserted at right of"+temp.data);
					break;
				}
				else {
					temp=temp.right;
				}
				
			}
			else {
				System.out.println("Duplicate elements are not allowed");
			break;
			}
		}
	}
	
	public boolean search(int data) {
		
		Node temp=root;
		while(temp!=null) {
			if(temp.data==data) {
				return true;
			}
			if(data<temp.data) {
				temp=temp.left;
			}
			else {
				temp=temp.right;
			}
		}
		return false;
		
	}
	public void inorder(Node r) {
		if(r!=null) {
			inorder(r.left);
			System.out.println(r.data);
			inorder(r.right);
		}
	}
	public void preorder(Node r) {
		if(r!=null) {
			System.out.println(r.data);
			inorder(r.left);
			
			inorder(r.right);
			
		}
	}
	public void postorder(Node r) {
		if(r!=null) {
			inorder(r.left);
			
			inorder(r.right);
			System.out.println(r.data);
		}
	}
	
	public static void main(String args[]) {
		BST b1=new BST();
		int ch=0,data;
		Scanner sc=new Scanner(System.in);
		do {
			System.out.println("\t1. Add Node");
			System.out.println("\t2. Search");
			System.out.println("\t3. Inorder");
			System.out.println("\t4. preorder");
			System.out.println("\t5. postorder");
			
			System.out.println("Enter your choice:");
			ch=sc.nextInt();
			
			switch(ch) {
			case 1:System.out.println("Enter data:");
					data=sc.nextInt();
					b1.addNode(data);
				break;
			
			
			case 2:
				System.out.println("Enter data to search");
				data=sc.nextInt();
				if(b1.search(data))
				{
					System.out.println("Data Found");
					
				}
				else {
					System.out.println("Data Found");
				}
				break;
			case 3 : b1.inorder(b1.root);	
			break;
			case 4 : b1.preorder(b1.root);
			break;
			case 5 : b1.postorder(b1.root);	
			break;
			
		}
		}while(ch!=0);
	}
}
