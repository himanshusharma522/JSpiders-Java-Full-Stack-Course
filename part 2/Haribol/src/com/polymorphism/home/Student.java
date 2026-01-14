package com.polymorphism.home;

import java.io.Serializable;

public class Student implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private int age;d
	private String name;
	private int roll;
	private long srno;
	private int subject;
	
	public int getAge() {
		return age;
	}
	public String getName() {
		return name;
	}
	public int getRoll() {
		return roll;
	}
	public long getSrno() {
		return srno;
	}
	public int getSubject() {
		return subject;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setRoll(int roll) {
		this.roll=roll;
	}
	public void setSrno(long srno) {
		this.srno=srno;
	}
	public void setSubject(int subject) {
		this.subject=subject;
	}

}
