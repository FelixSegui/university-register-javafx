package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

//Hej testar lol
//Weheeey

public class Teachers {

	private ObservableList<Teachers> listOfTeachers = FXCollections.observableArrayList();

	private String name;
	private String employeeID;
	private String address;
	private String titel;
	private double hourlySalery;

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

	// Methods

	public void creatTeacher(Teachers teacher) {
		this.listOfTeachers.add(teacher);
	}

	public void readTeacher() {

	}

	public void updateTeacher() {

	}

	public void deleteTeacher(Teachers teacher) {
		this.listOfTeachers.remove(teacher);
	}

}
