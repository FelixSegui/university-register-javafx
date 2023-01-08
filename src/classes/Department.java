package classes;

import javafx.collections.ObservableList;

import javafx.collections.FXCollections;

public class Department {

	private String name;
	private String address;
	private double budget;

	private ObservableList<Teacher> employedTeachers = FXCollections.observableArrayList();
	private ObservableList<Course> coursesAtDepartment = FXCollections.observableArrayList();

	// Constructor
	public Department(String name, String address, double budget) {
		this.name = name;
		this.address = address;
		this.budget = budget;
	}

	@Override
	public String toString() {
		return this.name;
	}

	public int calculateTotalCostsForDepartment() {

		int costsForDepartment = 0;
		for (Course tmpCourse : coursesAtDepartment) {
			costsForDepartment += tmpCourse.calculateTotalHourlySalaryAtCourse()
					* tmpCourse.calculateHoursForCourse();
		}
		return costsForDepartment;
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

	public ObservableList<Teacher> getEmployedTeachers() {
		return employedTeachers;
	}

	public ObservableList<Course> getCoursesAtDepartment() {
		return coursesAtDepartment;
	}

}
