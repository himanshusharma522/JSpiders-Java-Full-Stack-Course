class Prog1
{
public static void main(String[] args)
	{
	//create Array
	byte[] prog={12, 23, 64, 25, 46};
	//Access object refrence
	System.out.println(prog);
	//access length
	System.out.println(prog.length);
	//access the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	//value change
	prog[0]=00;
	prog[1]=11;
	prog[2]=22;
	prog[3]=33;
	prog[4]=44;
	//reaccess all the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	}
}