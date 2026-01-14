package com.prog1;

//Parent Class
class Animal {
 void eat() {
     System.out.println("Animal is eating...");
 }
}
 
//Child Class (Single Inheritance)
class Dog extends Animal {
 void bark() {
     System.out.println("Dog is barking...");
 }


 public static void main(String[] args) {
     Dog d = new Dog();   // Dog object

     d.eat();   // Parent class method
     d.bark();  // Child class method
 }
}
