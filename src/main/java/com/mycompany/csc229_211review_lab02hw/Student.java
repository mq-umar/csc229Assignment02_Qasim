package com.mycompany.csc229_211review_lab02hw;

/**
 *
 * @author MoaathAlrajab
 */
public class Student extends Person {
	// ToDo 1: Make this class a child of Person
	
	// ToDo 2: Fix the resulting errors
	
	// ToDo 3: Add a field for GPA and create setter and getter
	
	// ToDo 4: Add comments to your code

    //address & gpa variables
    private String address;
	private double gpa;

    //constructor for short age
	public Student(String name, short age) {
		super(name, age);
	}

    //constructor for int age
	public Student(String name, int age) {
		this(name, (short) age);
	}

    //methods for address
	@Override
	public String getAddress() {
		return address;
	}

	@Override
	public void setAddress(String address) {
		this.address = address;
	}

    //methods for gpa
	public double getGpa() {
		return gpa;
	}

	public void setGpa(double gpa) {
		this.gpa = gpa;
	}

	//output information
	public String displayStudent() {
		String addr = (address == null || address.isBlank()) ? "N/A" : address;
		return "Student { name = '" + getName() + " ', age = " + getAge() + ", address = '" + addr + "', gpa = " + gpa + "}";
	}
}