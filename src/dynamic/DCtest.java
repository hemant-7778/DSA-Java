package dynamic;

import java.util.Scanner;

public class DCtest {
	public static void main(String args[]) {
		DCLL d=new DCLL();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 data at Front");
		int i=0;
		while(i<5) {
			System.out.println("Add "+(i+1)+" data:");
			int data=sc.nextInt();
			if(!d.contains(data)) {
				d.addFront(data);
				i++;
			}
			else {
				System.out.println("data already exits");
				
			}
		}
		System.out.print("Your added data:");
		d.print();
		
		System.out.println("Enter 5 data at End:");
		int j=0;
		while(i<5) {
			System.out.println("Add "+(j+1)+" data:");
			int data=sc.nextInt();
			if(!d.contains(data)) {
				d.addEnd(data);
				j++;
			}
			else {
				System.out.println("data already exits");
				
			}
		}
		System.out.print("Your added data:");
		d.print();
		
	}
}
