class Car
{
public static void speed()
	{
	int top=160;
	System.out.println(top);
	}
public void bond()
	{
	final String stop="Car is stop";
	System.out.println(stop);
	}
public static void main(String[] args)
	{
	speed();
	Car.speed();
	Car c=new Car();
	c.speed();
	System.out.println(c);
	
	Car b=new Car();
	b.bond();
	System.out.println(b);
	


	}
}