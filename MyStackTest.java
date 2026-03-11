import java.util.Scanner;
class stack{
	int top;
	final int max;
	int arr[];
	stack(int size){
		max=size;
		top=-1;
		arr=new int[max];
	}
	void push(int ele){
		if(top==max-1){
			System.out.println("Stack Overflow");
			return ;
		}
		top++;
		arr[top]=ele;
		System.out.println("Element Push successfull");
	}
	void pop(){
		if(top==-1){
			System.out.println("Stack Underflow");
			return ;
		}
		top--;
		System.out.println("Element deleted");
	}
	void peek(){
		if(top==-1){
			System.out.println("Stack Underflow");
			return ;
		}
		System.out.println("Top Element: "+arr[top]);
	}
	void display(){
		for(int i=top;i>=0;i--){
			System.out.println(arr[i]);
		}
	}
}

class MyStackTest{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Stack Size: ");
		int size = sc.nextInt();
		stack s = new stack(size);
		while(true){
			System.out.println("===================Choice Selection=========================");
			System.out.println("Enter Operation\n1. Push\n2. Pop\n3. Peek\n4. Display\n5.Exit");
			int c=sc.nextInt();
			switch(c){
			case 1: System.out.print("Enter Element to push: ");
				s.push(sc.nextInt());
				break;
			case 2: s.pop();
			break;
			case 3: s.peek();
			break;
			case 4: s.display();
			break;
			case 5: System.out.println("System exit");
			System.exit(0);
			default: System.out.println("Invalid Choice");
			} 
		}
	}
}