package org.techhub.Repository;

import org.techhub.model.Patient;

public class HospitalBillingImpl  implements  HospitalBilling{
	
	public void calculateBill(Patient p) {
		double TotalBill=(p.getdays()*p.getcharge())+500;
		System.out.println("total bill="+TotalBill);
		
	}

}
