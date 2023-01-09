package classes;

import javafx.collections.ObservableList;

import java.util.Collections;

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
	
	public int calculateTotalCostsForDepartment(Department department) {
		int costsForDepartment = 0;
		for (Course tmpCourse : coursesAtDepartment) {
			costsForDepartment += tmpCourse.calculateTotalCostsForCourse(tmpCourse);
		}
		return costsForDepartment;
	}
	
	public int calculateTotalCostsForFirstCycleCoursesAtDepartment(Department department) {
		int costsForDepartment = 0;
		for (Course tmpCourse : coursesAtDepartment) {
			if(tmpCourse.getLevel() == "First Cycle") {			
			costsForDepartment += tmpCourse.calculateTotalCostsForCourse(tmpCourse);
			}
		}
		return costsForDepartment;
	}

	public int calculateTotalCostsForSecondCycleCoursesAtDepartment(Department department) {
		int costsForDepartment = 0;
		for (Course tmpCourse : coursesAtDepartment) {
			if(tmpCourse.getLevel() == "Second Cycle") {			
			costsForDepartment += tmpCourse.calculateTotalCostsForCourse(tmpCourse);
			} 
		}
		return costsForDepartment;
	}
	
	public int calculateTotalCostsForThirdCycleCoursesAtDepartment(Department department) {
		int costsForDepartment = 0;
		for (Course tmpCourse : coursesAtDepartment) {
			if(tmpCourse.getLevel() == "Third Cycle") {			
			costsForDepartment += tmpCourse.calculateTotalCostsForCourse(tmpCourse);
			}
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
