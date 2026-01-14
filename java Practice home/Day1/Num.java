/*class Num
{
public static void main(String[] args)
 {
checkEvenOdd(80);
 }
public static void checkEvenOdd(int n)
{
 if (n%2==0)
 {
  System.out.println("even");
 }
else{
 System.out.println("odd");
     }
}
}*/


class Num
{
public static void main(String[] args)
	{
	int si= simpleIntrest(5000, 3, 2);
	System.out.println(si);
	}
public static int simpleIntrest(int p, int r, int t)
	{
	return (p*r*t)/100;
	}
}