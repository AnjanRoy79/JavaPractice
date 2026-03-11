package javaPractise;


public class inheritance {
	static class A
	{
		
		int i=100;
		static int j=200;
		void print(){
			System.out.println("Print method");
		}
		static void display(){
			System.out.println("Display method");
		}
	}
	static class B extends A{
		
	}
	public static void main(String[] args) {
		System.out.println(A.j);
		A.display();
		System.out.println(B.j);	
		B.display();	
		A a1 = new A();
		System.out.println(a1.i);
		a1.print();
		B b1 = new B();
		System.out.println(b1.i);
		b1.print();

	

	}

}
