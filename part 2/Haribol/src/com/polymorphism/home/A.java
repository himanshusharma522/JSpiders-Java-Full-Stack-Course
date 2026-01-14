package com.polymorphism.home;

 class A {
   public void m1() {
	   System.out.println("A");
   }
}

class c extends A {
	int a = 10;
	int c = 20;

        final public void m1() {
        	
        System.out.print("B");
        }
}

class Test{
	public static void main(String[] args) {
		final B b = new B();
		
		System.out.println(b.a);
		System.out.println(b.c);
		
		b.a = 30;
		b.c = 40;
		
		System.out.println(b.a);
		System.out.println(b.c);
    }
}
