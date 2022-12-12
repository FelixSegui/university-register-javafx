package classes;

import javafx.collections.ObservableList;

import javafx.collections.FXCollections;

public class Department {

	private ObservableList<Courses> listOfCoursesAtDepartment = FXCollections.observableArrayList();
	private ObservableList<Department> departments = FXCollections.observableArrayList();

	private String name;
	private String address;
	private double budget;

	// Getters and setters

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public double getBudget() {
		return budget;
	}

	public void setBudget(double budget) {
		this.budget = budget;
	}

	// Methods

	public void creatDepartment(Department department) {
		this.departments.add(department);		
	}

	public void readDepartment() {

	}

	public void updateDepartment() {

	}

	public void deleteDepartment(Department department) {
		this.departments.remove(department);
	}
	
	public void staffCourses() {

	}

	public void addCourseToDepartment() {
		
		
		
	}

}
