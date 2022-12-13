package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Teacher {

	private String name;
	private String employeeID;
	private String address;
	private String title;
	private double hourlySalery;
	private ObservableList<Course> teaching = FXCollections.observableArrayList();
	

//constructors
	public Teacher(String name, String employeeID, String address, String title, double hourlySalery) {

	private Department department;
	private ObservableList<Course> teaching = FXCollections.observableArrayList();

//constructors
	public Teacher(String name, String employeeID, String address, String title, double hourlySalery, Department department) {
		this.name = name;
		this.employeeID = employeeID;
		this.address = address;
		this.title = title;
		this.hourlySalery = hourlySalery;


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

	public String getTitel() {
		return title;
	}

	public void setTitel(String titel) {

	public String getTitle() {
		return title;
	}

	public void setTitle(String titel) {
		this.title = titel;
	}

	public double getHourlySalery() {
		return hourlySalery;
	}

	public void setHourlySalery(double hourlySalery) {
		this.hourlySalery = hourlySalery;
	}
	
	public 


	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public ObservableList<Course> getTeaching() {
		return teaching;
	}

	public void setTeaching(ObservableList<Course> teaching) {
		this.teaching = teaching;
	}

	// Methods

}
