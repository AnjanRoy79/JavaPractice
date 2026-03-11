package javaPractise;
public class SwitchWithIfExample {

    public static void main(String[] args) {
        String itemType = "Book";
        double price = 60.00;
        int quantity = 6;
        String Level = "Silver";

        switch (itemType) {
            case "Electronics":
                System.out.println("Processing an Electronics item.");
                if (price > 1000) {
                    System.out.println("Applying a 10% discount for expensive electronics.");
                } else {
                    System.out.println("Standard processing for electronics.");
                }
                               break;

            case "Book":
                System.out.println("Processing a Book item.");
                if (Level.equals("Gold")) {
                    System.out.println("Gold member: Applying a 15% discount on books.");
                } else if (Level.equals("Silver")) {
                    System.out.println("Silver member: Applying a 10% discount on books.");
                } else {
                    System.out.println("No membership discount applicable for books.");
                }

                if (quantity > 1) {
                    System.out.println("Multiple books purchased, offering combined shipping.");
                }
                break;

            case "Groceries":
                System.out.println("Processing a Groceries item.");
                if (price > 50 && quantity > 5) {
                    System.out.println("Applying bulk discount for groceries.");
                } else {
                    System.out.println("Standard grocery processing.");
                }
                break;

            default:
                System.out.println("Processing an unknown item type.");
                if (price > 100) {
                    System.out.println("Item price is over 100, flagging for review.");
                }
                break;
        }
    }
}