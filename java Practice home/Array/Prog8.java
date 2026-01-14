class Prog8
{
public static void main(String[] args)
	{
	//Create array
	long[] prog={9834223457l,2423657621l,36567875l,7423435676l,2454565430l};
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
	prog[0]=213224532l;
	prog[1]=32654354l;
	prog[2]=5435346543l;
	prog[3]=34546555l;
	prog[4]=4355523444l;
	//reaccess all the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	}
}