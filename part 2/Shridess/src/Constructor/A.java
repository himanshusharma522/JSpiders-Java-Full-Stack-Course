package Constructor;

public class A {
	String name;	//Instance variables
	int roll;		//Instance variables
	A(String name, int roll)	//Constructor (parameterized)
	{
		this.name = name;
		this.roll = roll;
	}
	public static void main(String[] args) {
		A a = new A("Heeralal",48);	//Object Creation:- Object banta hai aur constructor call hota hai → values set ho jati hain.
		A a1 = new A("Haridas", 24);
		System.out.println(a.name);
		System.out.println(a.roll);
		System.out.println(a1.roll+ " " +a1.name);
	}
	
}
