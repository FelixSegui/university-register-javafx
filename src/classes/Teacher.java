package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Teacher {

	private String name;
	private String employeeID;
	private String address;
	private String title;
	private double hourlySalary;
	private ObservableList<Course> teaching = FXCollections.observableArrayList();
	private Department department;

//constructors
	public Teacher(String name, String employeeID, String address, String title, double hourlySalery, Department department) {
		this.name = name;
		this.employeeID = employeeID;
		this.address = address;
		this.title = title;
		this.hourlySalary = hourlySalery;
		this.department = department;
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

	public String getTitle() {
		return title;
	}

	public void setTitle(String titel) {
		this.title = titel;
	}

	public double getHourlySalery() {
		return hourlySalary;
	}

	public void setHourlySalery(double hourlySalery) {
		this.hourlySalary = hourlySalery;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public ObservableList<Course> getTeaching() {
		return teaching;
	}
}
