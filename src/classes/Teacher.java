package classes;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import java.util.Set;
import java.util.Iterator;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class Teacher {

	private String name;
	private String employeeID;
	private String address;
	private String title;
	private double hourlySalary;
	private Department department;
//	private double totalSalary;

	private ObservableList<Course> responsibleTeacher = FXCollections.observableArrayList();
	private HashMap<Course, Integer> teachingCourse;

	// constructors
	public Teacher(String name, String address, String title, double hourlySalary, Department department) {
		this.name = name;
		this.employeeID = createEmployeeID();
		this.address = address;
		this.title = title;
		this.hourlySalary = hourlySalary;
		this.department = department;
//		this.totalSalary=calculateTotalSalary();

		this.teachingCourse = new HashMap<Course, Integer>();
	}

	@Override
	public String toString() {
		return this.getName() + ",  " + this.employeeID;
	}

	// method add teacher teaching courses 
	public void addTeachingCourse(Course teachingCourse) {
		this.teachingCourse.put(teachingCourse, 0);
	}

	public void addHours(Course course, int hours) {
		int pastHours = teachingCourse.get(course);
		this.teachingCourse.put(course, pastHours + hours);
	}

	public void removeHours(Course course, int hours) {
		int pastHours = teachingCourse.get(course);
		this.teachingCourse.put(course, pastHours - hours);
	}

	/*
	
	
	// calculate cost for a teacher
	public double calculateTotalSalary(Course course) {

		int hoursWorked = teachingCourse.get(course);
		
		double totalSalary = this.hourlySalary * hoursWorked;

		return totalSalary;
	}

*/


//create employee ID
	public String createEmployeeID() {

		if (Teacher.this.getName().contains(" ")) {
			String[] splitNames = Teacher.this.getName().split("\\ ", 2);
			if (splitNames[0].length() < 2) {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setContentText("First name is too short!");
				alert.showAndWait();
				return null;
			} else if (splitNames[1].length() < 2) {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("Last name is too short!");
					alert.showAndWait();
					return null;
			} else {
				String part1 = splitNames[0];
				String part2 = splitNames[1];

				part1 = part1.substring(0, 2).toLowerCase();
				part2 = part2.substring(0, 2).toLowerCase();
				int min = 1000;
				int max = 9999;

				int x = (int) (Math.random() * ((max - min) + 1) + min);
				String teacherEmployeeID = part1 + x + part2;
				return teacherEmployeeID;
				}	
			} else {	
				Alert alert = new Alert(AlertType.ERROR);
				alert.setContentText("Please write first and last name");
				alert.showAndWait();
				return null;
			}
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

	public ObservableList<Course> getResponsibleTeacher() {
		return responsibleTeacher;
	}

	public HashMap<Course, Integer> getTeachingCourse() {
		return teachingCourse;
	}

}
