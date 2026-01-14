class Add
{
public static void add(int a)
	{
	System.out.println(a + 10);
	}
private static void add(int a, int b)
	{
	int z=a+b;
	System.out.println(z);
	}
static void add(float h)
	{
	System.out.println(h + 8);
	}
protected static void add(int a, int b, int c)
	{
	int total=a+b+c;
	System.out.println(total);
	}
public static void main(String[] args)
	{
	add(7);
	Add a=new Add();
	a.add(6,9);
	Add b=new Add();
	b.add(65.3f);
	add(4,8,2);
	}

}