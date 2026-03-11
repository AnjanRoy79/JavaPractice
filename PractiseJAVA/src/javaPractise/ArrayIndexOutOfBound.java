package javaPractise;


public class ArrayIndexOutOfBound {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        try {
            
            System.out.println("Accessing element at index 5: " + numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Tried to access an index that doesn't exist.");
            System.out.println("Exception message: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }
}
