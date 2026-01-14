class Employee
{
	static int employee_id;
	static String name="Himanshu Sharma";
	int age=22;
	String department;
	
	public static void display_details()
	{
	System.out.println(employee_id);
	System.out.println(name);
	System.out.println("employee name is Himanshu");
	System.out.println("salary is 50000");
	}
	
	public void updated_salary()
	{
	System.out.println(age);
	System.out.println(department);
	System.out.println("privious salary is 30000");
	System.out.println("updated salary is 50000");
	}
	public static void main(String[] args)
	{
	System.out.println(employee_id);
	System.out.println(name);
	System.out.println(new Employee().age);
	System.out.println(new Employee().department);
	//System.out.println(age);
	System.out.println(new Employee().name);
	display_details();
	new Employee().updated_salary();
	Employee f=new Employee();
	f.updated_salary();
	System.out.println(f);
	
	new Employee();
	new Employee();
	new Employee();
	new Employee();
	new Employee();
	
	System.out.println(new Employee());
	System.out.println(new Employee());
	System.out.println(new Employee());
	System.out.println(new Employee());
	System.out.println(new Employee());
	
	Employee e1=new Employee();
	Employee e2=new Employee();
	Employee e3=new Employee();
	Employee e4=new Employee();
	Employee e5=new Employee();
	
	System.out.println(e1 );
	System.out.println(e2);
	System.out.println(e3);
	System.out.println(e4);
	System.out.println(e5);

	}
}