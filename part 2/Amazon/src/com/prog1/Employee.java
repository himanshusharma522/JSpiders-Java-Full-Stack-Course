package com.prog1;

class Employee {
	void worker() {
		 System.out.println("Total worker is 500");
	 }
	}

	// child class
	class Manager extends Employee{
		static void staff() {
			System.out.println("Total Staff is 1000");
		}

	public static void main(String[] args) {
		Manager m = new Manager();
		
		m.worker();
		staff();
	}
	}

