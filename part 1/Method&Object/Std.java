class Std
{	
	int a;
	int b;
	int c=12;
	
	public void m2()
	{
	System.out.println(a);
	System.out.println(b);
	System.out.println(c);
	}
	public void m1()
	{
	m2();
	}
	
	public static void main(String[] args)
	{
	Std y=new Std();
	System.out.println(y.a);
	System.out.println(y.b);
	System.out.println(y.c);
	y.m2();
	y.m1();
	}
}