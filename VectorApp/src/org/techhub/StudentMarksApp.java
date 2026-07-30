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

import java.util.*;

public class StudentMarksApp {

	public static void main(String[] args) {
		Vector v=new Vector();
		
		Scanner in=new Scanner(System.in);
		System.out.println("enter number of student");
		int n=in.nextInt();
		
		
		
		for(int i=0;i<n;i++) {
			System.out.println("enter student id,name and marks");
			int id=in.nextInt();
			in.nextLine();
			String name=in.nextLine();
			int marks=in.nextInt();
			
			
			StudentMarks s=new StudentMarks(id,name,marks);
			v.add(s);
		}
		System.out.println("Student scoring above 60");
			for(int i=0;i<n;i++) {
				StudentMarks s1=(StudentMarks)v.get(i);
				if(s1.getMarks()>60) {
					
					
					System.out.println(s1.getId()+"\t"+s1.getName()+"\t"+s1.getMarks());
				}
			}
	}
}
				
			
		