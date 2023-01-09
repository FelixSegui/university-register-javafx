package classes;

import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javafx.collections.FXCollections;

public class Department {

	private String name;
	private String address;
	private double budget;

	private ObservableList<Teacher> employedTeachers = FXCollections.observableArrayList();
	private ObservableList<Course> coursesAtDepartment = FXCollections.observableArrayList();
	ObservableList<Integer> teacherHourlySalary = FXCollections.observableArrayList();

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
	
	public int calculateMedianSalary(Department department) {
	
		List<Integer> ints = new ArrayList<>();

		for (Teacher tmpTeacher : employedTeachers) {
		    int value = tmpTeacher.getHourlySalary();
		    ints.add(value);
		}
		Collections.sort(ints);
		
		int median;
		int n = ints.size();
        if (n % 2 == 1) {
            // Odd number of elements
            median = ints.get((n + 1) / 2);
        } else {
            // Even number of elements
            median = (ints.get(n / 2) + ints.get((n / 2) + 1)) / 2;
        }

       return median;
   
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
