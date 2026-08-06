package org.techhub.model;

import org.techhub.service.WIFI;

public class SmartAC  extends SmartDevice implements WIFI{
	private int temperature;
	
	 public SmartAC(String serialNumber, String name, int temperature)
	    {
	        super(serialNumber, name);
	        this.temperature = temperature;
	    }
	 
		public void operator() {
			System.out.println("Ac on");
			System.out.println("Temperature="+temperature);
		}
		public void connectwifi() {
			System.out.println("wifi connected");
		}
		

	}

	


