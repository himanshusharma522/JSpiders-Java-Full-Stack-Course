class Prog5
{
public static void main(String[] args)
	{
	//Create array
	double[] prog={983432.7d,345564.7d,235367.4d,4689d,7785422.1d};
	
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
	prog[0]=3212031250.55d;
	prog[1]=543674456.5d;
	prog[2]=836422d;
	prog[3]=966824d;
	prog[4]=765467543d;

	//reaccess all the index element
	System.out.println(prog[0]);
	System.out.println(prog[1]);
	System.out.println(prog[2]);
	System.out.println(prog[3]);
	System.out.println(prog[4]);
	}
}
