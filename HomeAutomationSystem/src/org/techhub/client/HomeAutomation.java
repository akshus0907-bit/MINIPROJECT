package org.techhub.client;

import org.techhub.model.SmartAC;
import org.techhub.model.SmartDevice;
import org.techhub.model.SmartFan;
import org.techhub.model.SmartLigth;
import org.techhub.service.WIFI;

public class HomeAutomation {

	public static void main(String[] args) {
		SmartDevice s;
		WIFI w;
		s=new SmartFan("ab12", "ush fan", 20);
		s.operator();
		w=(WIFI)s;
		w.connectwifi();
		
		s=new SmartLigth("pv23", "ligth", 30);
		s.operator();
		w=(WIFI)s;
		w.connectwifi();
		
		s=new SmartAC("23er", "samrtAc", 40);
		s.operator();
		w=(WIFI)s;
		w.connectwifi();
		
		
		

	}

}
