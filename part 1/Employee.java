class Employee
{
	static String collage_name;
	static int rollno=48;
	int total_student;
	int total_teacher;
	
	public void Employee()
	{
	System.out.println("There are 500 employee");
	}
	public static void Worker()
	{
	System.out.println("There are 2000 worker");
	}
	public static void main(String[] args)
	{
	
	
	Worker();
	new Employee().Worker();
	Employee e=new Employee();
	e.Worker();
	System.out.println(e);
	}
}