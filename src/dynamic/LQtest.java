package dynamic;

import java.util.Scanner;

public class LQtest {
	public static void main(String []args) {
		LQueue<Integer> l1=new LQueue<Integer>(5);
		int ch;
		int data;
		Scanner sc=new Scanner(System.in);
		do {
			System.out.println("1. Enqueue");
			System.out.println("2. Dequeue");
			System.out.println("3. Display");
			System.out.println("0. Exit");
			System.out.println("Enter your choice");
			ch=sc.nextInt();
			switch(ch) {
			case 1:System.out.println("Enter data:");
			data=sc.nextInt();
			l1.enQueue(data);
			break;
			case 2:System.out.println("Deleted number:"+l1.deQueue());
			break;
			case 3:
				l1.display();
			}
		}while(ch!=0);
	}
}
