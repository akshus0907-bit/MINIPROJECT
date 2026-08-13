package org.techhub;

import java.util.HashMap;
import java.util.Map.Entry;

public class StudentMarks {

	public static void main(String[] args) {
		
		HashMap<String , Integer>marks=new HashMap<>();
		marks.put("aksh", 33);
		marks.put("nish", 66);
		
		 for (Entry<String, Integer> entry : marks.entrySet()) {
			 System.out.println(entry.getKey()+" "+entry.getValue());
		 }

	}

}
