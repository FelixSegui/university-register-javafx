package classes;

import java.lang.reflect.Array;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Teacher {

	private String name;
	private String employeeID;
	private String address;
	private String title;
	private double hourlySalary;
	private Department department;
//Kanske overrida nånting
	
	private ObservableList<Course> responsibleTeacher = FXCollections.observableArrayList();
	
	
	
	//Hashmap (namnet på hashmap . get key)
	private ObservableList<Course> teachingCourse = FXCollections.observableArrayList();

//constructors
	public Teacher(String name, String employeeID, String address, String title, double hourlySalary, Department department) {
		this.name = name;
		this.employeeID = employeeID;
		this.address = address;
		this.title = title;
		this.hourlySalary = hourlySalary;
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

	public void setTitle(String title) {
	 this.title = title;
		}

	public double getHourlySalary() {
		return hourlySalary;
	}

	public void setHourlySalary(double hourlySalary) {
		this.hourlySalary = hourlySalary;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public ObservableList<Course> getTeachingCourse() {
		return teachingCourse;
	}

	public ObservableList<Course> getResponsibleTeacher() {
		return responsibleTeacher;
	}
}
