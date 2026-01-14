class Ram
{
	public static void a()
	{
	Ram r=new Ram();
	System.out.println("Hello");
	return;
	}
	private static void b()
	{
	Ram r=new Ram();
	System.out.println("Hy");
	return;
	}
	protected static void c()
	{
	Ram r=new Ram();
	System.out.println("Hell");
	return;
	}
	static void d()
	{
	Ram r=new Ram();	
	System.out.println("Vishal");
	return;
	}
	public void e()
	{
	System.out.println("Himanshu");
	return;
	}
	private void f()
	{
	System.out.println("Hayyy");
	return;
	}
	protected void g()
	{
	System.out.println("Vishnu");
	return;
	}
	void h()
	{
	System.out.println("Abhi");
	return;
	}
		
	public static void main(String[] args)
	{
	System.out.println("Ram is running successfully");
	Ram r=new Ram();
	a();
	b();
	c();
	d();
	r.e();
	r.f();
	r.g();
	r.h();
	Ram.a();
	Ram.b();
	Ram.c();
	Ram.d();
	//System.out.println(Ram.e);
	/*System.out.println(Ram.f);
	System.out.println(Ram.g);
	System.out.println(Ram.h);*/
	r.a();
	r.b();
	r.c();
	r.d();
	r.e();
	r.f();
	r.g();
	}
}