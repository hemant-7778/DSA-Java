package demo;

public class test {
	public static void main(String []args) {
		SLL s1=new SLL();
		s1.addFront(10);
		s1.addFront(20);
		s1.addFront(30);
		s1.addLast(15);
		s1.addLast(25);
		s1.addLast(35);
		s1.deleteFront();
		s1.deleteLast();
		System.out.println(s1);
		s1.reverse();
		System.out.println(s1);
		s1.insert(50, 2);
		System.out.println(s1);
		s1.delete(2);
		System.out.println(s1);
		s1.insert(10, 2);
		s1.insert(10, 3);
		System.out.println(s1);
		s1.delete(10);
		System.out.println(s1);
		
		}
}
