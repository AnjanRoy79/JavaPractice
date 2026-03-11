package javaPractise;
public class LogicalOperatorsExample {
	public static void main(String[] args) {
		int a = 10;
		{
        int b = 5;
        boolean condition1 = a > b; 
        boolean condition2 = a < 20; 
        boolean condition3 = a == b;

        // AND (&&)
        System.out.println("condition1 and 2 are: " + (condition1 && condition2)); 
        System.out.println("condition1 and 3 are: " + (condition2 && condition3));
        
        // OR (||)
        System.out.println("condition1 or 3: " + (condition1 || condition3)); 
        System.out.println("condition3 or|2: " + (condition2 || condition3)); 
	}
	}
}
