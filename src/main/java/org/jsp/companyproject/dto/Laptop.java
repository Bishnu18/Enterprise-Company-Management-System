package org.jsp.companyproject.dto;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Laptop {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String brand;
	
	 @OneToOne
	    private Employee employee;

	 public int getId() {
		 return id;
	 }

	 public void setId(int id) {
		 this.id = id;
	 }

	 public String getBrand() {
		 return brand;
	 }

	 public void setBrand(String brand) {
		 this.brand = brand;
	 }

	 public Employee getEmployee() {
		 return employee;
	 }

	 public void setEmployee(Employee employee) {
		 this.employee = employee;
	 }

}
