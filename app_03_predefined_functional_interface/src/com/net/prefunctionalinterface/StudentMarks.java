package com.net.prefunctionalinterface;

public class StudentMarks {
	
	private String name;
	private int mathsMarks;
	private int socialMarks;
	private int PhysicsMarks;
	
	public StudentMarks()
	{
		
	}
	
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getMathsMarks() {
		return mathsMarks;
	}


	public void setMathsMarks(int mathsMarks) {
		this.mathsMarks = mathsMarks;
	}


	public int getSocialMarks() {
		return socialMarks;
	}


	public void setSocialMarks(int socialMarks) {
		this.socialMarks = socialMarks;
	}


	public int getPhysicsMarks() {
		return PhysicsMarks;
	}


	public void setPhysicsMarks(int physicsMarks) {
		PhysicsMarks = physicsMarks;
	}


	public StudentMarks(String name, int mathsMarks, int socialMarks, int physicsMarks) {
		super();
		this.name = name;
		this.mathsMarks = mathsMarks;
		this.socialMarks = socialMarks;
		PhysicsMarks = physicsMarks;
	}
	
	

}
