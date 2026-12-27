package Graph;

class GP{
	int ver;
	int arr[][];
	public GP(int size) {
		ver=size;
		arr=new int[size][size];
	}
}


public class graph {
	GP g= new GP(7);
	public void insert(int st,int en) {
		g.arr[st][en]=1;
	}
	public void display() {
		for(int i=0;i<=g.arr.length;i++) {
		
			for(int j=0;j<g.arr[0].length;j++) {
				
				System.out.print(g.arr[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static void main(String []args) {
		graph g1=new graph();
		g1.insert(0, 1);
		g1.insert(1,2);
		g1.insert(1, 4);
		g1.insert(2,3);
		g1.insert(2,4);
		g1.insert(3,4);
		g1.insert(4,5);
		g1.insert(6,3);
		g1.display();
	}
}
