class Student11
{
	public static void studentDetails()
		{
		//Array Declaration and Initialization (Reference Created)
		byte[] age={34,46,27,54,24}; 
		
		//size (length) of the array
		System.out.println("length of age array:"+age.length);
		
		//Access each element by reference (index)
		System.out.println(age[0]);   //original age
		System.out.println(age[1]);   //original age
		System.out.println(age[2]);   //original age
		System.out.println(age[3]);   //original age
		System.out.println(age[4]);   //original age


		//Reinitialize the array (new reference assigned)
 		age=new byte[]{2,33,44,55,66};
		
		//Reaccess each element after reinitialization
		System.out.println("Length of new array: " + age.length);
		System.out.println("age[0] =" +age[0]);
		System.out.println("age[1] =" +age[1]);
		System.out.println("age[2] =" +age[2]);
		System.out.println("age[3] =" +age[3]);
		System.out.println("age[4] =" +age[4]);
		
		 
		} 
	public static void students_details()
		{
		short [] rollno={48,21,34,66,12};

		System.out.println("length of rollno array:"+rollno.length);

		//Access each element by reference (index)
		System.out.println(rollno[0]);   //original age            
		System.out.println(rollno[1]);   //original age
		System.out.println(rollno[2]);   //original age
		System.out.println(rollno[3]);   //original age
		System.out.println(rollno[4]);   //original age

		//Reinitialize the array (new reference assigned)
		rollno = new short[]{45 ,53 ,65 ,36 ,53};

		//Reaccess each element after reinitialization
		System.out.println("rollno[0] = " + rollno[0]);
	    	System.out.println("rollno[1] = " + rollno[1]);
		System.out.println("rollno[2] = " + rollno[2]);
		System.out.println("rollno[3] = " + rollno[3]);
   		System.out.println("rollno[4] = " + rollno[4]);
		}
		
		
	public static void main(String[] args)
		{
		studentDetails();
		students_details();
		}
}