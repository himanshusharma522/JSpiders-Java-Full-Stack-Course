class Math
{
    public static void main(String[] args)
    {
	int num=17;
	String result = (num%2==0)? "even" : "odd";
	System.out.println(result);
   	
	int a=10,b=20,c=5;
	String largestno=(a>b&&a>c)? "a is greater"
			 :(b>a&&b>c)? "b is largest"
			 :"c is largest";
	System.out.println(largestno);
	
	int marks=35;
	String resultt=(marks>=35)? "Pass":"Fail";
	System.out.println(resultt);
	
	
	int subjectmarks=79;
	String percent=(subjectmarks>=90)? "Excellent"
	:(subjectmarks>=75)? "Good"
	:(subjectmarks>=50)? "Average"
	:"poor";
	System.out.println(percent);
	}
}
