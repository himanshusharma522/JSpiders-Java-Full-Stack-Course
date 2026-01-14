class Prog6
{
public static void main(String[] args)
	{
	//Create array
	char[] arr={'H','I','M','A','N','S','H','U'};
	
	//access object refrence
	System.out.println(arr);

	//access length
	System.out.println(arr.length);

	//access all the index element
	System.out.println(arr[0]);
	System.out.println(arr[1]);
	System.out.println(arr[2]);
	System.out.println(arr[3]);
	System.out.println(arr[4]);
	System.out.println(arr[5]);
	System.out.println(arr[6]);
	System.out.println(arr[7]);

	//value change
	arr[0]='H';
	arr[1]='A';
	arr[2]='R';
	arr[3]='I';
	arr[4]='D';
	arr[5]='A';
	arr[6]='S';

	//reaccess all the index element
	System.out.println(arr[0]);
	System.out.println(arr[1]);
	System.out.println(arr[2]);
	System.out.println(arr[3]);
	System.out.println(arr[4]);
	System.out.println(arr[5]);
	System.out.println(arr[6]);
	System.out.println(arr[7]);
	}
}
