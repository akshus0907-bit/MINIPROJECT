package org.techhub;

import java.util.Vector;

public class EmployeeVectApplication {
	
	public static void main(String []args) {
		Vector v=new Vector();
		v.add(new Employee("abc ", 1,1000));
		v.add(new Employee ("mno ", 2, 2000));
		System.out.println("disaply employee detail");
		
		for(Object obj:v) {
			Employee e2=(Employee)obj;
			
			System.out.println(e2.getname() +"\t" +e2.getid()+"\t"+e2.getsal());
		}
	}
}