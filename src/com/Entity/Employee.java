package com.Entity;

public class Employee {
	private int eid;
	private String ename;
	private double esalary;
	private long econtact;
	public Employee(int eid, String ename, double esalary, long econtact) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.esalary = esalary;
		this.econtact = econtact;
	}
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getEsalary() {
		return esalary;
	}
	public void setEsalary(double esalary) {
		this.esalary = esalary;
	}
	public long getEcontact() {
		return econtact;
	}
	public void setEcontact(long econtact) {
		this.econtact = econtact;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", esalary=" + esalary + ", econtact=" + econtact + "]";
	}

	
	}
	