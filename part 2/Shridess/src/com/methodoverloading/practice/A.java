package com.methodoverloading.practice;

public class A {
	long c;		//default
	
	A(){
	c=40;
	}
public static void main(String[] args) {
	A a = new A();
	System.out.println(a);
	System.out.println(a.c) ;
}

}  