package com.prog1;
// Parent Class
class Computer {
	 void type() {
		 System.out.println("Desktop Window");
	 }
	}

	// child class
	class Features extends Computer{
		void processor() {
			System.out.println("intel I7");
		}

	public static void main(String[] args) {
		Features f = new Features();
		
		f.type();
		f.processor();
	}
	}

