package javaPractise;
class Animals{
	void speak()
	{
		System.out.println("Animal Speaking");
	}
}
class Mammal extends Animals{
	void speak()
	{
		System.out.println("Mammal Speaking");
	}
}
class Dogs extends Mammal{
	void speak()
	{
		System.out.println("BOW BOW");
	}
}

public class overriding {
	public static void main(String args[])
	{
		Mammal m1=new Mammal();
		m1.speak();
		Animals a1=new Animals();
		a1.speak();
		Dogs d1=new Dogs();
		d1.speak();
	}
}
