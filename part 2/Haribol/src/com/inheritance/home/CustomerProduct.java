package com.inheritance.home;
//Customer has product
public class CustomerProduct {
	public static void main(String[] args) {
		Product p1=new Product("tv", 10000);
		Product p2=new Product("mobile", 80000);
		Product p3=new Product("oven", 15000);
		Product[] p=new Product[3];
		p[0]=p1;
		p[1]=p2;
		p[2]=p3;
		Customer c=new Customer("a",p);
	}
}
class Customer{
	String name;
	//has product
	Product[] product;
	public Customer(String[] name, Product[] product) {
		this.name = name;
		this.product  
	}
}
