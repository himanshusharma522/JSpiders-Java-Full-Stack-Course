package com.prog1;
// parent class
class Vechicle {
 void modle() {
	 System.out.println("Model is Tata Tiago 2024");
 }
}

// child class
class Engine extends Vechicle{
	void launch() {
		System.out.println("Launched in 2019");
	}

public static void main(String[] args) {
	Engine l = new Engine();
	
	l.modle();
	l.launch();
}
}