package org.techhub;
import java.util.*;
import java.util.function.Consumer;
public class ListIteratorApplication {
	
	private static int prev;

	public static void main(String[]args) {
		Vector v=new Vector();
		v.add(5);
		v.add(9);
		v.add(12);
		v.add(11);
		v.add(8);
		
		System.out.println(v.size());
		System.out.println(v.contains(12));
		v.remove(1);
		System.out.println(v);
		v.clear();
		System.out.println(v);
		System.out.println(v.isEmpty());
	}
}
		
		/*int count=0;
		for(int i=0;i<v.size();i++) {
			Object obj=v.get(i);
			if((int) obj % 2!=0) {
				count++;
			}
		}
		System.out.println(count);
	}
}
		
		int max=(int)v.get(0);
		for(int i=1;i<v.size();i++) {
			Object obj= v.get(i);
			if((int)obj>max) {
				max=(int)obj;
			}
		}
		System.out.println(max);
			
		}

		
		/*int sum=0;
		for(int i=0;i<v.size();i++) {
		Object obj =v.get(i);
		sum=sum+(int)obj;

		}
		System.out.println(sum);
	}
}
		
		
		
		ListIterator li=v.listIterator(0);
		System.out.println("Data travelling using forwaerd direction");
		while(li.hasNext()) {
			Object ele =li.next();
			System.out.println(ele);
			}
		li=v.listIterator(v.size());
		while(li.hasPrevious()) {
			Object previous=li.previous();
			if((int) previous==30) {
				li.add(1000);
			}
		}
		System.out.println("Data travelling using backward direction");
		li =v.listIterator(v.size());
		while(li.hasPrevious()) {
			Object previous =li.previous();
			System.out.println(previous);
		}
		}
	

}
		
		System.out.println("Before sorting ");
		for(Object obj:v) {
			System.out.print(obj+"\t");
		}
		for(int i=0; i<v.size();i++) {
			for(int j=(i+1);j<v.size();j++) {
				Object perv =v.get(i);
				Object next =v.get(j);
				if((int)prev>(int)next){
				
				v.set(i,next);
				v.set(i, next);
			}
		}
		
	}
	System.out.println("\nAfter sorting");
	   for(Object obj:v) {
		   System.out.print(obj+"\t");
	   }
		
	}
}*/
		
