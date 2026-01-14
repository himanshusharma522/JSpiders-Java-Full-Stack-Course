class Prog3
{
public static void main(String[] args)
	{
	//Create array
	int[] prog={12,24,36,48,50};
	//access object refrence
	System.out.println(prog);
	//length
	System.out.println(prog.length);
	//access all the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	//value change
	prog[0]=21;
	prog[1]=32;
	prog[2]=33;
	prog[3]=43;
	prog[4]=54;
	//reaccess all the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	}
}