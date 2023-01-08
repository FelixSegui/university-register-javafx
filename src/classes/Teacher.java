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
	private int hoursWorked;

	private ObservableList<Course> responsibleTeacher = FXCollections.observableArrayList();
	private HashMap<Course, Integer> teachingCourse = new HashMap<Course, Integer>();

	// constructors
	public Teacher(String name, String address, String title, double hourlySalary, Department department) {
		this.name = name;
		this.employeeID = createEmployeeID();
		this.address = address;
		this.title = title;
		this.hourlySalary = hourlySalary;
		this.department = department;
	}

	@Override
	public String toString() {
		return this.getName() + ",  " + this.employeeID;
	}

	public void addTeachingCourse(Course teachingCourse) {
		this.teachingCourse.put(teachingCourse, 0);
	}

	public void removeTeachingCourse(Course teachingCourse) {
		this.teachingCourse.remove(teachingCourse, 0);

	}

	public void addHours(Course course, int hours) {
		int pastHours = teachingCourse.get(course);
		int newHours = pastHours + hours;
		this.teachingCourse.put(course, newHours);
		
		//varför behöver vi inte ha med denna här:
		//this.hoursWorked = newHours;
		
	}

	public void removeHours(Course course, int hours) {
		int pastHours = teachingCourse.get(course);
		int newHours = pastHours - hours;
		this.teachingCourse.put(course, newHours);
	}

	// calculate cost for a teacher at a course
	public double calculateTotalSalary(Course course) {

		int hoursWorked = teachingCourse.get(course);
		double totalSalary = this.hourlySalary * hoursWorked;
	
		return totalSalary;
	}

	
//create employee ID
	public String createEmployeeID() {

		if (Teacher.this.getName().contains(" ")) {
			String[] splitNames = Teacher.this.getName().split("\\ ", 2);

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

		return employeeID;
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

	public int getHoursWorked() {
		return hoursWorked;
	}

	public void setHoursWorked(int hoursWorked) {
		this.hoursWorked = hoursWorked;
	}

	public ObservableList<Course> getResponsibleTeacher() {
		return responsibleTeacher;
	}

	public HashMap<Course, Integer> getTeachingCourse() {
		return teachingCourse;
	}

	public double getTotalCredits(Teacher teacher) {

		double totalCredits = 0;

		for (Course tmpCourse : teacher.getResponsibleTeacher()) {
			totalCredits += tmpCourse.getCourseCredits();
		}
		return totalCredits;
	}


}
