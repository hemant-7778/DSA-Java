package demo;

public class postFixEval {
	public static int calResult(int no1,int no2,char ch) {
		switch(ch) {
		case '+':return no1+no2;
		case '-':return no1-no2;
		case '*':return no1*no2;
		case '/':return no1/no2;
		}
		return 0;
	}
	
	public static int postfix(String str) {
		int res =0;
		myStack<Integer> s1=new myStack<Integer>(str.length());
		for(char ch:str.toCharArray())
		{
			if(ch>='0'&&ch<='9') {
				s1.push(ch-'0');
			}
			else {
				int no2=s1.pop();
				int no1=s1.pop();
				res=calResult(no1,no2,ch);
				s1.push(res);
			}
		}
		return s1.pop();
	}
	
	public static void main(String args[]) {
		String str="954+*";
		System.out.println("Result:"+postfix(str));
	}
}
