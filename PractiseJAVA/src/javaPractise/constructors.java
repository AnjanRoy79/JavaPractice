package javaPractise;

class constructors{
	int i;
	int j;
	constructors(int I, int J)
	{
		i=I;
		j=J;
	}
	void display()
	
	{
		System.out.println("Value of i:" +i);
		System.out.println("Value of j:"+j);
}
	public static void main(String[] args)
	{
		
		constructors  pc1 = new constructors(10,20);
		constructors pc2 = new constructors(30,40);
		System.out.println(pc1.i);
		System.out.println(pc2.i);
		pc1.display();
		pc2.display();
	}
}