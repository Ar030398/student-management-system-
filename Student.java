

package com.studentmanagement;

public class Student {

	private int id;
	private String name;
	private int age;
	private String standard;
	private double marks;
	private boolean pass;

	public Student(int id, String name, int age, String standard, double marks) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.standard = standard;
		this.marks = marks;
		calculateResult();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getStandard() {
		return standard;
	}

	public void setStandard(String standard) {
		this.standard = standard;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	public void updateMarks(double marks) {
	    this.marks = marks;
	    calculateResult();
	}

	
	private void calculateResult() {
		pass= marks >=40;
	}

	public boolean isPass() {
	    return pass;
	}
	

	@Override
	public String toString() {
		return "id=" + id + 
				", name=" + name +
				", age=" + age +
				", standard=" + standard +
				", marks="+ marks + 
				", result= "+ (pass ? "pass": "fail");

	}

}
