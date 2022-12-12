package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Teacher {

	private String name;
	private String employeeID;
	private String address;
	private String titel;
	private double hourlySalery;

	public Teacher(String name, String employeeID, String address, String titel, double hourlySalery) {
		
		
	}
	
	
	// Getters and setters

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(String employeeID) {
		this.employeeID = employeeID;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getTitel() {
		return titel;
	}

	public void setTitel(String titel) {
		this.titel = titel;
	}

	public double getHourlySalery() {
		return hourlySalery;
	}

	public void setHourlySalery(double hourlySalery) {
		this.hourlySalery = hourlySalery;
	}

	//Methods
	
	

}
