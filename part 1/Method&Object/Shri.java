class Shri
{
	public static byte a()
	{
	System.out.println("Hello");
	return 1;
	}
	public static int b()
	{
	System.out.println("Hy");
	return 3;
	}
	public static short c()
	{
	System.out.println("Himansh");
	return 5;
	}
	public static long d()
	{
	System.out.println("Vishal");
	return 72345l;
	}
	public static float e()
	{
	System.out.println("Vishnu");
	return 9.8f;
	}
	public static double f()
	{
	System.out.println("Abhishek");
	return 11.8d;
	}
	public static char g()
	{
	System.out.println("Sahil");
	return 'a';
	}
	public static boolean h()
	{
	System.out.println("M");
	return true;
	}
		
	//Non-static method which use Primitive return type

	public byte i()
	{
	System.out.println("Hell");
	return 2;
	}
	public int j()
	{
	System.out.println("Himanshu");
	return 4;
	}
	public short k()
	{
	System.out.println("Him");
	return 6;
	}
	public long l()
	{
	System.out.println("Balki");
	return 823421l;
	}
	public float m()
	{
	System.out.println("Manshuka");
	return 10.6f;
	}
	public double n()
	{
	System.out.println("Abhi");
	return 12.4d;
	}
	public char o()
	{
	System.out.println("Akash");
	return 57;
	}
	public boolean p()
	{
	System.out.println("true");
	return true;
	}

	
	public static void main(String[] args)
	{
	//--It gives only statements not return values

	//a();
	//b();
	//c();
	//d();
	//e();
	//f();
	//g();
	//h();
	
	//Access Static method with its return value
	//---1.--It gives statements and return value--
	System.out.println(a());
	System.out.println(b());
	System.out.println(c());
	System.out.println(d());
	System.out.println(e());
	System.out.println(f());
	System.out.println(g());
	System.out.println(h());
	//System.out.println(i());

	
	
	/*System.out.println(s.a());
	System.out.println(s.b());
	System.out.println(s.c());
	System.out.println(s.d());
	System.out.println(s.f());
	System.out.println(s.g());
	System.out.println(s.h());*/
	
	
	//---2.--Return value  store in a varible and access method 

	//Shri o=new Shri();
	byte by1=a();
	int i1=b();
	short s1=c();
	long l1=d();
	float f1=e();
	double d1=f();
	char c1=g();
	boolean b1=h();
	
	
	
	//---3.--Only print Return values--
	System.out.println(by1);
	System.out.println(i1);
	System.out.println(s1);
	System.out.println(l1);
	System.out.println(f1);
	System.out.println(d1);
	System.out.println(c1);
	System.out.println(b1);
	
	//Access Non-Static method with its return value
	Shri s=new Shri();
	System.out.println(s.i());
	System.out.println(s.j());
	System.out.println(s.k());
	System.out.println(s.l());
	System.out.println(s.m());
	System.out.println(s.n());
	System.out.println(s.o());
	System.out.println(s.p());
	
	
	//s.i();
	//s.j();
	//s.k();
	//s.l();
	//s.m();
	//s.n();
	//s.o();
	//s.p();
	
	//s.float f=i();
	//s.float v=o.j();
	//s.double d=k();
	//s.double u=o.l();
	//s.char c=m();
	//s.char t=o.n();
	//s.boolean q=o();
	//s.boolean n=o.p();
	
	//Method Return value  store in a varible and access method 
	byte by2=a(); 
	int i2=b();
	short s2=c();
	long l2=d();
	float f2=e();
	double d2=f();
	char c2=g();
	boolean b2=h();
	
	//---3.--Only print Return values--
	System.out.println(by2);
	System.out.println(s2);
	System.out.println(i2);
	System.out.println(l2);
	System.out.println(f2);
	System.out.println(d2);
	System.out.println(c2);
	System.out.println(b2);


	
	System.out.println("Shri is running successfully");
	}
}