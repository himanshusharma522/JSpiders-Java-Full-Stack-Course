class Student1
{
	public static String name;
	public long id;
	public int rollno=48;
	public static long srno=22090115940038l;
	
	private static int semester;
	private int subject;
	private int total_subjects=8;
	private static int total_teachers=5;
	
	protected static String class_head;
	protected int lecture_time;
	protected String totallecture_time="seven hours";
	protected static float semester1_CGPA=62.34f;
	
	static float percentage;
	int passout;
	String city="Sirsa";
	static String state="Haryana";
	
	public static void student_details()
	{
		System.out.println(name);
		System.out.println(srno);
	}
	public void school_details()
	{	
		Student1 s1=new Student1();
		System.out.println("obj ref:"+s1.id);
		int rollno=3456;
		System.out.println(this.rollno);
		long id=52642;
		System.out.println(id);
		System.out.println(this.id);
		System.out.println(rollno);
	}
	
	private static void course()
	{
		System.out.println(semester);
		System.out.println(total_teachers);
	}
	private void course_details()
	{
		System.out.println(subject);
		System.out.println(total_subjects);
	}
	
	protected static void student_marks()
	{
		System.out.println(class_head);
		System.out.println(semester1_CGPA);
	}
	protected void student_result()
	{
		int totallecture_time=1345;
		System.out.println(totallecture_time);
		System.out.println(lecture_time);
		System.out.println("obj ref:"+this.totallecture_time);
	}
	
	static void getscore()
	{
		System.out.println(percentage);
		System.out.println(state);
	}
	void marks_details()
	{
		System.out.println("normal cmt:"+city);
		System.out.println(passout);
		System.out.println("objj ref:"+this.city);
		System.out.println("---------");
		getscore();
		student_result();
	}

	public static void main(String[] args)
	{
		Student1 s1=new Student1();
		
		System.out.println("name:"+name);
		System.out.println("id:"+s1.id);
		System.out.println("rollno:"+s1.rollno);
		System.out.println("srno:"+srno);
		System.out.println("semester:"+semester);
		System.out.println("subject:"+s1.subject);
		System.out.println("total_subjects:"+s1.total_subjects);
		System.out.println("total_teachers:"+total_teachers);
		System.out.println("class_head:"+class_head);
		System.out.println("lecture_time:"+s1.lecture_time);
		System.out.println("totallecture_time:"+s1.totallecture_time);
		System.out.println("semester1_CGPA:"+semester1_CGPA);
		System.out.println("percentage:"+percentage);
		System.out.println("passout:"+s1.passout);
		System.out.println("city:"+s1.city);
		System.out.println("state:"+s1.state);
		
		student_details();
		new Student1().school_details();
		course();
		new Student1().course_details();
		student_marks();
		new Student1().student_result();
		getscore();
		new Student1().marks_details();	

	}
	
}