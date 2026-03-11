package javaPractise;



public class ReverseStringwithoutfunction {

    public static void main(String[] args) {
        String originalString = "String Reverse without using inbuild reverse function";
        System.out.println("Original String: " + originalString);
 
        char[] characters = originalString.toCharArray();

      
        String reversed = "";
        for (int i = characters.length - 1; i >= 0; i--) {
            reversed += characters[i];
        }

    
        System.out.println("Reversed string: " + reversed);

      
    }
}

