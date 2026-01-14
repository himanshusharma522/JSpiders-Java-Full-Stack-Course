package com.methodOverloading.home;

class Constructor {
public static void add(int a, int b) {
	System.out.println(a + b);
	}
public static void add(float c, float d) {
	System.out.println(c + d);
	}
}
class Demo{
public static void main(String[] args) {

	
	Constructor.add(32,43);
	Constructor.add(23.54f, 22.43f);
}
}
