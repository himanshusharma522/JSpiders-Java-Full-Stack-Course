package com.polymorphism.home;

import java.io.Serializable;

public class Employee implements Serializable {
	private int age;
	private String name;
	private long contact;
	private long srno;
	private int salary;
	
	public int getAge() {
		return age;
	}
	public String getName() {
		return name;
	}
	public long getContact() {
		return contact;
	}
	public long getSrno() {
		return srno;
	}
	public int getSalary() {
		return salary;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setContact(long contact) {
		this.contact=contact;
	}
	public void setSrno(long srno) {
		this.srno=srno;
	}
	public void setSalary(int salary) {
		this.salary=salary;
	}

}

