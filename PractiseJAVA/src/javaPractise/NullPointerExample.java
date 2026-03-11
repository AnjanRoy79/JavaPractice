package javaPractise;


public class NullPointerExample {
    public static void main(String[] args) {
        String message = null;

        try {
            // Attempt to call a method on a null object
            System.out.println("Message length: " + message.length());
        } catch (NullPointerException e) {
            System.out.println("Error: Tried to access a method on a null object.");
            System.out.println("Exception message: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }
}