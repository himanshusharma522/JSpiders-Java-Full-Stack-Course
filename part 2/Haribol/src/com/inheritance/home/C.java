 package com.inheritance.home;

 interface Fruit{
	 	void printName();
 }
 
class Apple implements Fruit{
	int price = 10;
	
	public void printName() {
		System.out.println("apple");
	}
}

class Mango implements Fruit {
	int price = 30;
	
	public void printName/() {
		System.out.println("Mango");
	}
}
class Orange implements Fruit{
	int price = 40;
	
		
		public void printName() {
			System.out.println("orange");
		}
}


public class C {
	public static void main(String[] args) {
		
		Fruit f = new Orange();
		f.printName();
		
		//downcasting
		if (f instanceof Orange) {
			Orange o = (Orange) f;
			System.out.println(o.price);
		}
		if (f instanceof Mango) {
			Mango m = (Mango) f;
			System.out.println(m.price);
		}
		if (f instanceof Apple) {
			Apple a = (Apple) f;
			System.out.println(a.price);
		}
	}
}
