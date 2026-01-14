package com.prog1;
//Parent Class
class Shape {
	void square() {
		 System.out.println("Square");
	 }
	}

	// child class
	class ShapeDetails extends Shape{
		void rectengle() {
			System.out.println("Print Rectengle Shape");
		}

	public static void main(String[] args) {
		ShapeDetails s = new ShapeDetails();
		
		s.square();
		s.rectengle();
	}
	}

