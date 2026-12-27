package dynamic;

public class test {
 public static void main(String []args) {
	 DynamicStack d1=new DynamicStack();
	 d1.push(new employee(101,"rehan"));
	 d1.push(new employee(102,"harsh"));
	 d1.push(new employee(103,"kaushik"));
	 d1.display();
	 d1.pop();
	 d1.display();
 }
}
