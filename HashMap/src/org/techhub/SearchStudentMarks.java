package org.techhub;
import java.util.*;

public class SearchStudentMarks {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		HashMap<String ,Integer>marks=new HashMap<>();
		
		System.out.println("enter number of student");
		int n=in.nextInt();
		in.nextLine();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter name");
			String name=in.next();
			
			System.out.println("enter marks");
			int mark=in.nextInt();
			in.nextLine();;
			marks.put(name, mark);
			
			
			
		
		}
		
		System.out.println("enter name student search");
		String SearchName=in.nextLine();
     if(marks.containsKey(SearchName)) {
    	 System.out.println(SearchName+ " "+marks.get(SearchName));
     }
     else {
    	 System.out.println("Student no found");
     }
	}
}
