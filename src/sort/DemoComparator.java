package sort;

import java.util.Arrays;

class Student implements Comparable<Student>{
	int id;
	String name;
	double percentage;
	
	public Student(int id, String name, double percentage) {
		this.id = id;
		this.name = name;
		this.percentage = percentage;
	}

	
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		return (int) (this.percentage - o.percentage);
	}


	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", percentage=" + percentage + "]";
	}
	
	
}

public class DemoComparator{
	public static void main(String args[]) {
		Student[] st = new Student[5];
		st[0] = new Student(101,"kaushik",99);
		st[1] = new Student(102,"Harsh",92);
		st[2] = new Student(103,"Hemant",89);
		st[3] = new Student(104,"Pravin",9);
		st[4] = new Student(105,"Ram",23);
		
		for(Student s : st ) {
			System.out.println(s);
		}
		
		Arrays.sort(st);
		
		System.out.println("after sorting");
		for(Student s : st ) {
			System.out.println(s);
		}
		
		
	}
}
