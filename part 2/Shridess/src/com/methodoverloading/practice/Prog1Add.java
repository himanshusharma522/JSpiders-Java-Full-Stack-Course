package com.methodoverloading.practice;

public class Prog1Add {
	int p;	// Class variable declare
	//default
	Prog1Add(){		//Default Constructor
		p=35;
	}
public static void main(String[] args) {
	Prog1Add p = new Prog1Add();	//Object Creation
	System.out.println(p);		//Print Object
	System.out.println(p.p);	//Print the variable value
	
}
}
