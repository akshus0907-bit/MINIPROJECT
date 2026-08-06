package org.techhub.model;

public abstract class SmartDevice {
	protected String SerialNumber;
	protected  String name;
	
	public SmartDevice(String SerialNumber ,String name) {
		this.SerialNumber=SerialNumber;
		this.name=name;
	}
	
	public abstract void operator();
	
	public final void securityPolicy() {
		System.out.println("manufacture security policy applied");
		
	}
}
	