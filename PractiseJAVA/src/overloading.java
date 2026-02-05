

class Overload {
	void addition(int a, int b) {
		int result = a + b;
	}
	
	void addition(int a, float b) {
		
	}
	
	void addition(float a, int b) {//13.3, 10
	
	}
	
	void addition(float a, float b) {
		
	}
	
	void addition(int a, int b, int c) {
		int result = a + b + c;
	}
	
}
class SubOverload extends Overload {
	
	void addition(int a, int b, int c, int d) {
		
	}
	
	
	
}
public class overloading {
	public static void main(String[] args) {
		SubOverload sub = new SubOverload();
		sub.addition(10,10.13f);
	}
}
