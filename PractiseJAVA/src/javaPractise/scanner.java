package javaPractise;
import java.util.*;
public class scanner {

	public static void main(String[] args) {
		Scanner details = new Scanner(System.in);
		
        System.out.print("Enter item type (e.g., Electronics, Book, Groceries): ");
        String itemType = details.nextLine().toLowerCase();

        System.out.print("Enter price: ");
        double price = details.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = details.nextInt();
        
        details.nextLine();
                System.out.print("Enter membership level (e.g., Gold, Silver, None): ");
                
        String Level = details.nextLine().toLowerCase();
        
        switch (itemType) 
        {
        case "electronics":
            System.out.println("Processing an Electronics item.");
            if (price > 1000) {
                System.out.println("Applying a 10% discount for expensive electronics.");
            } else {
                System.out.println("Standard processing for electronics.");
            }
            break;

        case "book":
            System.out.println("Processing a Book item.");
        
            if ("gold".equals(Level)) {
                System.out.println("Gold member: Applying a 15% discount on books.");
            } else if ("silver".equals(Level)) {
                System.out.println("Silver member: Applying a 10% discount on books.");
            } else {
                System.out.println("No membership discount applicable for books.");
            }

            if (quantity > 1) {
                System.out.println("Multiple books purchased, offering combined shipping.");
            }
            break;

        case "groceries":
            System.out.println("Processing a Groceries item.");
            if (price > 50 && quantity > 5) {
                System.out.println("Applying bulk discount for groceries.");
            } else {
                System.out.println("Standard grocery processing.");
            }
            break;

        default:
            System.out.println("Processing an unknown item type: " + itemType);
            if (price > 100) {
                System.out.println("Item price is over 100, flagging for review.");
            }
            break;
    }

    
        details.close();

	}

}
