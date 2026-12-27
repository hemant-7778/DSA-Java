package dynamic;

public class tester {
	public static void main(String []args) {
		DLL l1=new DLL();
		l1.insert("Rehan",1);
		l1.insert("Kaushik",2);
		
		System.out.println("Linked list:");
		l1.print();
		l1.insert("harsh",2);
		
		System.out.println("");
		l1.delete("Rehan");
		l1.print();
		System.out.println("");
		System.out.println("Reverse LL:");
		l1.printRev();
	}
}
