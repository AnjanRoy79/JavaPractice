package javaPractise;
public class Operators {
	public static void main(String[] args) 
	{
		int a = 2;
		int b = 3;
		int c = 4;
		
		int result = ++a + ++c + b++ + --c + --a + a++ + a-- + b++ + c++ + --b;
		
		//a = 3-2-3-2
		//b = 3-4-5-4
		//c = 4-5-4-5
		//result = 3+5+3+4+2+2+3+4+4+4 = 34
		
		System.out.println(result);
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		 
		
		
	}

	}


