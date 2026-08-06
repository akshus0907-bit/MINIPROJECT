package org.techhub.model;

import org.techhub.service.WIFI;

public class SmartLigth extends SmartDevice implements WIFI{
	
	 int brightness;
	
	public SmartLigth(String SerialNumber ,String name,int brightness) {
		super(SerialNumber ,name);
		this.brightness=brightness;
	}
	public void operator() {
		System.out.println("light On");
		System.out.println("Brightness="+brightness);
		
	}
	public void connectwifi() {
		System.out.println("wifi connected");
	}
	

}
