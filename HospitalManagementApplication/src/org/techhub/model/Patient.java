package org.techhub.model;

public class Patient {

	
			private int id;
			private String name;
			private int days;
			private int charge;
			
			public Patient(int id,String name,int days,int charge){
				this.id=id;
				this.name=name;
				this.days=days;
				this.charge=charge;
			}
			
			public void setid(int id) {
				this.id=id;
			}
			public int getid(){
				return id;
			}
			public void setname(String name) {
				this.name=name;
			}
			public String getname() {
				return name;
			}
			public void setdays(int days) {
				this.days=days;
			}
			public int getdays() {
				return days;
			}
			public void setcharge(int charge) {
				this.charge=charge;
			}
			public int getcharge() {
				return charge;
			}
			
			}

