 package com.prog1;

public class Prog1 {
	public class Contact {
		//area of square
		public static void area(int side) {
		System.out.println(side*side);
	}
		public static void area(int length, int breadth) {
			//rectangle
			System.out.println(length*breadth);
		}
		public static void show() {
			System.out.println("hyy ");
		}
		public static void show(String name) {
			System.out.println(name);
		}
		public static void show(int age) {
			System.out.println(age);
		}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			area(7,7);
			area(5,6);
			show("himanshu");
			show(22);
		}

	}

}
