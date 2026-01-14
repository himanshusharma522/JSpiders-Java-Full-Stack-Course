package com.constructor.home;

public class A {

	A(){
		this(10);
		System.out.println("non con");
		
	}
	A(int a){
		System.out.println("1 par");
	}
	A(int a, String b){
		this();
		System.out.println("2 par");
	}
	public static void main(String[] args) {
		A a = new A(10,"java");
	}
}
