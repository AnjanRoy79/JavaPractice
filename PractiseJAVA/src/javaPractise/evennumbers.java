package javaPractise;
import java.util.*;

public class evennumbers {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>();
			for (int i =1; i<=20; i++){
				numbers.add(i);
			}
			System.out.println(" The even/odd numbers between 1 and 20 are:");
			for (int number : numbers) {
				if ( number %2==0) {
					System.out.println(number);
				}
				
				
				
			}

	}

}
