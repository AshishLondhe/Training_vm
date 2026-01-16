package com.cencora.springdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Ticket {
	private int id;
	private String desc;
	
	@Autowired
	private Employe employe;
	
	public Ticket() {
		
	}
	public Ticket(int id,String desc) {
		this.id=id;
		this.desc=desc;
	}
	
//	@Autowired
	public Employe getEmploye() {
		return employe;
	}
	
//	@Autowired
	public void setEmploye(Employe employe) {
		this.employe=employe;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	
	void raised() {
		System.out.printf("Ticket raised: %d - %s -%s",id,desc,employe);
	}
	
	
}
