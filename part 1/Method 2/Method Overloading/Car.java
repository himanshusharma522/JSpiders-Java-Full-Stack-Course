class Car
{
public static void main(String[] args)
	{
	
	}
public static void speed()
	{
	int top=160;
	System.out.prinntln(top);
	}
public void break()
	{
	String stop="Car is stop";
	System.out.println(stop);
	}
public static void main(String[] args)
	{
	speed();
	Car.speed();
	Car c=new Car();
	c.Speed();
	System.out.println(c);
	}
}