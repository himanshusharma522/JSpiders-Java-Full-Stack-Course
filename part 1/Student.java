class Student{
	public static void StudentRollno()
	{
	System.out.println("There are 53 students");
	}
	public void StudentDetails()
	{
	System.out.println("All the student are passed above 80% marks");
	}

	public static void main(String[] args)
	{
	StudentRollno();
	new Student().StudentDetails();
	
	Student s=new Student();
	s.StudentDetails();
	System.out.println(s);
	}
}