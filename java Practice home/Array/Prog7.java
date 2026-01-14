class Prog7
{
public static void main(String[] args)
	{
	//Create array
	boolean[] arr={true,false,true,true,false};
	
	boolean[] prog = new boolean[6];
	
	//access object refrence
	System.out.println("Array 1 is:"+ arr);
	
	System.out.println("Array 2 is:"+ prog);


	//access length
	System.out.println("Array 1 is:"+ arr.length);
	
	System.out.println("Array 2 is:"+ prog.length);
	

	//access all the index element
	System.out.println("Array 1 is:");
	System.out.println(arr[0]);
	System.out.println(arr[1]);
	System.out.println(arr[2]);
	System.out.println(arr[3]);
	System.out.println(arr[4]);
	
	System.out.println("Array 2 is:");
	prog[0]=true;
	prog[1]=false;
	prog[2]=false;
	prog[3]=false;
	prog[4]=true;
	prog[5]=true;
	
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	System.out.println(prog[5]);
	
	//value change
	arr[0]=false;
	arr[1]=false;
	arr[2]=true;
	arr[3]=true;
	arr[4]=true;
	
	prog[0]=false;
	prog[1]=false;
	prog[2]=true;
	prog[3]=false;
	prog[4]=false;
	prog[5]=false;
	
	
	//reaccess all the index element
	System.out.println("Array 1 is:");
	System.out.println(arr[0]);
	System.out.println(arr[1]);
	System.out.println(arr[2]);
	System.out.println(arr[3]);
	System.out.println(arr[4]);
	
	System.out.println("Array 2 is:");
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	System.out.println(prog[5]);
	}
}
