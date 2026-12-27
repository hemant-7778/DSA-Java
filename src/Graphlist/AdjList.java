package Graphlist;

import java.util.LinkedList;
import java.util.Queue;

class Node{
	int data;
	Node next;
	public Node(int d) {
		data=d;
		next=null;
	}
	
}
class Graph{
	int ver;
	Node head[];
	boolean visited[];
	public Graph(int size) {
		ver=size;
		head=new Node[size];
		visited=new boolean[size];
	}
	public void addEdge(int s,int e) {
		Node n1=new Node(e);
		if(head[s]==null) {
			head[s]=n1;
		}
		else {
			Node temp=head[s];
			while(temp.next!=null) {
				temp=temp.next;
			}
			temp.next=n1;
		}
		
		Node n2=new Node(s);
		if(head[e]==null) {
			head[e]=n2;
		}
		else {
			Node temp=head[e];
			while(temp.next!=null) {
				temp=temp.next;
			}
			temp.next=n2;
		}
	}
	
	public void dfs(int start){
		System.out.print(start+" ");
		visited[start]=true;
		Node temp=head[start];
		while(temp!=null) {
			if(!visited[temp.data]) {
				visited[temp.data]=true;
				dfs(temp.data);
			}
			temp=temp.next;
		}
	}
	
	public void bfs(int start) {
		boolean[] visited=new boolean[ver];
		Queue<Integer> q=new LinkedList<>();
		visited[start]=true;
		q.add(start);
		while(!q.isEmpty()) {
			int current=q.poll();
			System.out.print(current+" ");
			Node temp=head[current];
			while(temp!=null) {
				if(!visited[temp.data]) {
					visited[temp.data]=true;
					q.add(temp.data);
				}
				temp=temp.next;
			}
		}
	}

	public void display() {
		for(int i=0;i<head.length;i++) {
			System.out.print("["+i+"]::");
			Node temp=head[i];
			while(temp!=null) {
				System.out.print(temp.data+"->");
				temp=temp.next;
				
			}
			System.out.println("Null");
		}
	}
}

public class AdjList {
	public static void main(String args[]) {
		Graph g=new Graph(8);
		g.addEdge(0,1);
		g.addEdge(0,4);
		g.addEdge(0,7);
		g.addEdge(1,3);
		g.addEdge(1,7);
		g.addEdge(3,4);
		g.addEdge(4,5);
		g.addEdge(5,6);
		g.addEdge(6,7);
		g.display();
		System.out.println("DFS:");
		g.dfs(1);
		System.out.println("\nBFS:");
		g.bfs(1);
	}
}
