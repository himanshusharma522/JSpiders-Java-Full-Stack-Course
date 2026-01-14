class Prog2
{
public static void main(String[] args)
	{
	//create array
	short[] prog={12,23,34,45,56,67};
	//access object refrence
	System.out.println(prog);
	//access length
	System.out.println(prog.length);
	//access all the endex element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	System.out.println(prog[5]);
	//value change
	prog[0]=91;
	prog[1]=92;
	prog[2]=93;
	prog[3]=94;
	prog[4]=95;
	prog[5]=96;
	//reaccess all the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);	
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	System.out.println(prog[5]);
	}
}