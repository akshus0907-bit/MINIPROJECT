package org.techhub.service;
import org.techhub.model.Employees;
public class SortServiceImpl implements SortService {
	public void  sort(Employees e[]) {
		
		for(int i=0;i<e.length-1;i++) {
			for(int j=0;j<e.length-1;j++) {
				if(e[j].getSalary()>e[j+1].getSalary()) {
					
					Employees temp=e[j];
					e[j]=e[j+1];
					e[j]=temp;
					
				}
			}
		}
		  System.out.println("Employees sorted by salary:");

		    for(int i=0; i<e.length; i++) {
		        System.out.println(
		            e[i].getId() + " " +
		            e[i].getName() + " " +
		            e[i].getSalary()
		        );
		    }
		}
		
	}


