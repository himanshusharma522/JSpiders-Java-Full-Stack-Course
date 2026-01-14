package com.methodoverloading.practice;

public class B {
	int z;
	B(){
	z=50;
	}
	public static void main(String[] args) {
	B z = new B();
	System.out.println(z);
	System.out.println(z.z);
	}

}
