package org.techhub;
import java.util.*;


public class StudentManagementApplication {
	public static void main(String []args) {
		Vector v=new Vector();
		
		do{
			Scanner in=new Scanner(System.in);
		
		System.out.println("1.add new Student\n2.view all student \n3.search student by id \n4.delete student by id \n5.count student \n6.Exit");
		System.out.println("enter your choice");
		int choice=in.nextInt();
		switch(choice) {
		case 1:
		  System.out.println("enter id,name ,brach ,percenate");
		  int id=in.nextInt();
		  String name=in.next();
		  String branch=in.next();
		  float percentage=in.nextFloat();
		  
		   Student s=new Student(id,name,branch,percentage);
		   boolean b=v.add(s);
		   if(b) {
			   System.out.println("student added successfully");
		   }
		   else {
			   System.out.println("student is not added");
		   }
		   break;
		   
		   
		case 2:
			if(v.size()!=0) {
				for(Object obj:v) {
					s=(Student)obj;
					
					System.out.println(s.getid()+"\t"+ s.getname() + "\t"+s.getbranch() +"\t"+s.getpercentage());
			}
		}
			
			else {
				System.out.println("no student data present in collectio");
			}
			break;
			
			
		case 3:
			if(v.isEmpty()) {
				System.out.println("collection is empty");
				
			}
			else {
				System.out.println("enter student id  for search");
				int StudentId=in.nextInt();
				int index =-1;
				
				for(Object obj:v) {
					Student s1=(Student)obj;
				if(s1.getid()==StudentId && v.indexOf(s1)!=-1) {
					index =v.indexOf(s1);
				}
				}
			
			if(index !=-1) {
				System.out.println("student  found successfully");
			}
			else {
				System.out.println("student not fount ");
			}
				}
			break;
			
			
		case 4:
			if(v.isEmpty()) {
				System.out.println("collection is empty");
				
			}
			else {
				System.out.println("enter id for delete stdent ");
				int StuId=in.nextInt();
				int index=-1;
				for(Object obj:v) {
					Student s2=(Student)obj;
					
					if(s2.getid()==StuId && v.indexOf(s2)!=-1) {
						index =v.indexOf(s2);
						
						break;
					}
				}
				if(index!=-1) {
					v.remove(index);
					System.out.println("Student deleted sucessfully");
					
					}
				else {
					System.out.println("student not fount");
				}
			}
				break;
				
				
				case 5:
					System.out.println("Number of Student in vector ="+v.size());
					break;
			
					
				case 6:
					System.out.println("thanku \n application close sucessucfully");
					System.exit(0);
			
			
	}
		
		
	}while(true);
}
}
