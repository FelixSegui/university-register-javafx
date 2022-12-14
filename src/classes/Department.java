package classes;

import javafx.collections.ObservableList;

import javafx.collections.FXCollections;

public class Department {

	private ObservableList<Course> listOfCoursesAtDepartment = FXCollections.observableArrayList();
<<<<<<< Updated upstream

	private String name;
	private String address;
	private double budget;
	private ObservableList<Teacher> listOfTeachersAtDepartment = FXCollections.observableArrayList();

	public Department(String name, String address, double budget) {
		this.name = name;
		this.address = address;
		this.budget = budget;
=======

	private String Departmentname;
	private String Departmentaddress;
	private double Departmentbudget;
	private ObservableList<Teacher> listOfTeachersAtDepartment = FXCollections.observableArrayList();

	public Department(String name, String address, double budget) {
		this.Departmentname = name;
		this.Departmentaddress = address;
		this.Departmentbudget = budget;
>>>>>>> Stashed changes

	}

	// Getters and setters

	public String getName() {
		return Departmentname;
	}

	public void setName(String name) {
		this.Departmentname = name;
	}

	public String getAddress() {
		return Departmentaddress;
	}

	public void setAddress(String address) {
		this.Departmentaddress = address;
	}

	public double getBudget() {
		return Departmentbudget;
	}

	public void setBudget(double budget) {
		this.Departmentbudget = budget;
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
<<<<<<< Updated upstream
		// TODO Auto-generated method stub
		
	}

=======
	
	}

	

>>>>>>> Stashed changes
}
