package com.constructor.home;

class Animal1 extends Object{

	Animal(int a){
		
		System.out.println(a);
		System.out.println("Animal");
	}
	Animal(){
		
	}
}

class Dog extends Animal{
	
	Dog(){
		System.out.println("dog");
	}
}

public class B   {
public static void main(String[] args) {
	
	Dog d = new Dog();
}
}