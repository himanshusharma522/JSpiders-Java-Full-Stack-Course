class Prog4
{
public static void main(String[] args)
	{
	//Create array
	float[] prog={323.3f,345.7f,367.4f,489.9f,502.4f};
	
	//access object refrence
	System.out.println(prog);

	//access length
	System.out.println(prog.length);

	//access all the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);

	//value change
	prog[0]=2112.4f;
	prog[1]=3223.6f;
	prog[2]=4334.8f;
	prog[3]=5445.10f;
	prog[4]=6556.2f;

	//reaccess all the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	}
}