class A
{
public static void m1()
{
System.out.println("HY");
m1();
}
public static void main(String[] args)
{
System.out.println("start");
m1();
}
}