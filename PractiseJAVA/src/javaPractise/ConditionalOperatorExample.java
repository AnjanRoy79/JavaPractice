package javaPractise;
public class ConditionalOperatorExample  {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
         

        // Using the conditional operator to find the maximum of two numbers
        
        int max = (a > b) ? a : b; {
        System.out.println("The maximum number is: " + max);
        }

        // Using the conditional operator to check if a number is even or odd
        int num = 8;
        String parity = (num % 2 == 0) ? "even" : "odd";
        System.out.println(num + " is " + parity);
        }
    
}