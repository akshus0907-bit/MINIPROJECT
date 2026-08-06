package org.techhub.model;

import org.techhub.service.WIFI;

public class SmartFan extends SmartDevice implements WIFI {
	int speed;
	
	public SmartFan(String SerialNumber ,String name ,int speed) {
		super(SerialNumber ,name);
		this.speed=speed;
		
	}
	public void operator() {
		System.out.println("fan on");
		System.out.println("speed="+speed);
	}
	public void connectwifi() {
		System.out.println("wifi connected");
	}
	

}
