package com.prog1;

public class Demo {
	public static void astra(char ch) {
	System.out.println(ch);
	}
	public static void astra(char ch,int count) {
		for(int i = 0 ; i <= count ; i++)
		System.out.println(ch+" ");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		astra('d');
		astra('h',5);
	}

}