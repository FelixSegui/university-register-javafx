package classes;

import javafx.collections.ObservableList;

import javafx.collections.FXCollections;

public class Department {

	private ObservableList<Course> listOfCoursesAtDepartment = FXCollections.observableArrayList();

	private String name;
	private String address;
	private double budget;
	private ObservableList<Teacher> listOfTeachersAtDepartment = FXCollections.observableArrayList();

	public Department(String name, String address, double budget) {
		this.name = name;
		this.address = address;
		this.budget = budget;

	}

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
	
	public ObservableList<Course> getListOfCoursesAtDepartment() {
		return listOfCoursesAtDepartment;
	}

	public void setListOfCoursesAtDepartment(ObservableList<Course> listOfCoursesAtDepartment) {
		this.listOfCoursesAtDepartment = listOfCoursesAtDepartment;
	}

	public ObservableList<Teacher> getListOfTeachersAtDepartment() {
		return listOfTeachersAtDepartment;
	}

	public void setListOfTeachersAtDepartment(ObservableList<Teacher> listOfTeachersAtDepartment) {
		this.listOfTeachersAtDepartment = listOfTeachersAtDepartment;
	}

	// Methods



	public void staffCourses() {

	}

	public void addCourseToDepartment() {

	}

	public static void remove(Department departmentRemove) {
		// TODO Auto-generated method stub
		
	}

}
