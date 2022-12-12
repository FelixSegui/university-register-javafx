package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Teacher {

	private String name;
	private String employeeID;
	private String address;
	private String title;
	private double hourlySalery;

	private ObservableList<Course> responsibleTeacher = FXCollections.observableArrayList();

//constructors
	public Teacher(String name, String employeeID, String address, String title, double hourlySalery) {
		this.name = name;
		this.employeeID = employeeID;
		this.address = address;
		this.title = title;
		this.hourlySalery = hourlySalery;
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
		this.title = titel;
	}

	public double getHourlySalery() {
		return hourlySalery;
	}

	public void setHourlySalery(double hourlySalery) {
		this.hourlySalery = hourlySalery;
	}

	// Methods

	public void addResponsibleTeacher(Course responsibleTeacher) {
		this.responsibleTeacher.add(responsibleTeacher);
	}

	public Course findResponsibleTeacher(String employeeID) {
		for(Teacher responsibleTeacher : responsibleTeacher) {
			if(responsibleTeacher.getEmployeeID().equals(employeeID));
			
			
			
		}
	}

}
