/*Question 119: Write a Java program to implement hospital billing system using interface
Asked In Practice Assignment
Create a POJO class Patient with fields id, name, daysAdmitted, and chargePerDay.
Create an interface HospitalBilling with method calculateBill(Patient p).
Add ?500 service charge.

Input:
Enter id: 1
Enter name: Riya
Enter days: 3
Enter charge per day: 2000

Output:
Total Bill : 6500*/



package org.techhub.client;
import java.util.*;

import org.techhub.Repository.*;
import org.techhub.model.Patient;
public class Main {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		
		System.out.println("enter id");
		int id=in.nextInt();
		
		in.nextLine();
		
		System.out.println("enter name");
		String name =in.nextLine();
		
		
		System.out.println("enter days");
		int days=in.nextInt();
		
		
		System.out.println("enter charge per day");
		int charge=in.nextInt();
		
		   Patient patient = new Patient(id, name, days, charge);

	        HospitalBilling hospital = new HospitalBillingImpl();

	        hospital.calculateBill(patient);

	        in.close();
	    }
	}