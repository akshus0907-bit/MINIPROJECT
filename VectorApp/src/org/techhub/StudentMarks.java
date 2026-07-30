/*Q11. Create a POJO class Student with fields:
id
name
marks
Store 5 students in a Vector and display students who scored more than 60 marks.
Description
Program should:
Create Student class with getters/setters
Store objects in Vector
Apply condition marks > 60
Display qualified students
Input
101 Rahul 55 
102 Amit 78 
103 rushi 88 
104 Pooja 45 
105 Kiran 67
Output
Students scoring above 60:

102 Amit 78
103 rushi 88
105 Kiran 67*/



package org.techhub;

public class StudentMarks {
	private int id;
	private String name;
	private int marks;
	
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

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public StudentMarks() {}
	
	 public StudentMarks(int id,String name,int marks) {
		 this.id=id;
		 this.name=name;
		 this.marks=marks;
	 }
	 
		
	}


