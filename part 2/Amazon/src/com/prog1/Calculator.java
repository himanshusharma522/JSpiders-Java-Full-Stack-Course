package com.prog1;

public class Calculator {
	
	public static void add(int n1 , int n2) {
		System.out.println(n1 + n2);	
		}
	public static void add(int n1, int n2, int n3) {
		System.out.println(n1 + n2 +n3);	
	}
	public static void add(double n1, double n2) {
		System.out.println(n1 + n2);	
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add(10,20,30);
		add(20,30);
		add(10.1,10.3); 
	}

}
