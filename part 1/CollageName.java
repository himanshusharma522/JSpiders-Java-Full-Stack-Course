class CollageName
{
static String studentname="Himanshu";
static int studentid=48;
long mobileno=9672404073l;
long srno=22090115930048l;
	public static void professor()
	{
	System.out.println("total professor in the collage is 30");
	}
	public void student()
	{
	System.out.println("total student in bca class is 60");
	}
	public static void worker()
	{
	System.out.println("total worker in collage is 20");
	}
	public void studentresult()
	{
	System.out.println("85% students are pass in bca class");
	}
	public static void main(String[] args)
	{
	System.out.println(studentname);
	System.out.println(studentid);
	System.out.println(new CollageName().mobileno);
	CollageName c=new CollageName();
	System.out.println(c.mobileno);
	System.out.println(new CollageName().srno);
	CollageName b=new CollageName();
	System.out.println(b.srno);
	}
	
}