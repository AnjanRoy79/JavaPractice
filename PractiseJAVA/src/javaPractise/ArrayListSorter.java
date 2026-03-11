package javaPractise;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListSorter {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);
 
        System.out.println("ArrayList 0f numbers before sorting: " + numbers);
        Collections.sort(numbers);
        System.out.println("ArrayList 0f numbers after sorting (ascending): " + numbers);

      
        ArrayList<String> names = new ArrayList<>();
        names.add("alpha");
        names.add("gamma");
        names.add("beta");
        names.add("theta");

        System.out.println("ArrayList of Strings before sorting: " + names);
        Collections.sort(names); 
        System.out.println("ArrayList of Strings after sorting (alphabetical): " + names);
    }
}

