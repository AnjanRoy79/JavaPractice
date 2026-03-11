package javaPractise;

import java.lang.StringBuilder;


public class StringReverser {

    public static void main(String[] args) {

        
        String originalString = "String Reverse using inbuild reverse function";
        System.out.println("Original String: " + originalString);
        
        StringBuilder stringBuilder = new StringBuilder(originalString);
        stringBuilder.reverse();
        String reversedString = stringBuilder.toString();

        
        System.out.println("Reversed String: " + reversedString);
    }
}