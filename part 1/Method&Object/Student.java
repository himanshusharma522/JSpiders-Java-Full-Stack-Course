class Student
{
	static int school_id;
	static String school_name="Himanshu";
	int rollno=48;
	int class_name;
	
	public static void StudentDetails()
	{
		System.out.println(school_name);
		System.out.println(school_name);
	}   
	public void SchoolDetails()
	{
		System.out.println(school_name);
		System.out.println(rollno);
	 }                
	
	public static void main(String[] args)
	{
		System.out.println(school_id);
		System.out.println(school_name);
		System.out.println(new Student().rollno);
		System.out.println(new Student().class_name);
		StudentDetails();
		new Student().SchoolDetails();
		Student s=new Student();
		s.SchoolDetails();
		System.out.println(s);
	
		new Student();
		new Student();
		new Student();
		new Student();
		new Student();
		
		System.out.println(new Student());
		System.out.println(new Student());
		System.out.println(new Student());
		System.out.println(new Student());
		System.out.println(new Student());
		
		Student s1=new Student();
		Student s2=new Student();
		Student s3=new Student();
		Student s4=new Student();
		Student s5=new Student();
		
		System.out.println(s1 );
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s5);
		}
}