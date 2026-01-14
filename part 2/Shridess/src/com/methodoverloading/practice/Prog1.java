package com.methodoverloading.practice;

public class Prog1 {
	float a;
		//default
		Prog1(){
			a=15.3f;
		}
	public static void main(String[] args) {    
	Prog1 p = new Prog1();
	System.out.println(p);
	System.out.println(p.a);
	}
}
