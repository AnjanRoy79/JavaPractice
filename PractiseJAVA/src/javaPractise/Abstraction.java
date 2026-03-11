package javaPractise;


abstract class Animal {
	abstract void speak();
}


class Cat extends Animal {
	void speak() {
		System.out.println("Meow-Meow");
	}
}

class Dog extends Animal {
	void speak() {
		System.out.println("Bhow-Bhow");
	}
}


public class Abstraction {

	public static void main(String[] args) {
		
		Cat c1 = new Cat();
		c1.speak();
		
		Dog d1 = new Dog();
		d1.speak();

	}

}