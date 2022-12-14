package classes;

import javafx.collections.ObservableList;

import javafx.collections.FXCollections;

public class Department {

	private String name;
	private String address;
	private int budget;

	private ObservableList<Teacher> employedTeachers = FXCollections.observableArrayList();

	// Constructor
	public Department(String name, String address, int budget) {
		this.name = name;
		this.address = address;
		this.budget = budget;
	}
	
	@Override
	public String toString() {
		return this.name;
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

	public int getBudget() {
		return budget;
	}

	public void setBudget(int budget) {
		this.budget = budget;
	}

	public ObservableList<Teacher> getEmployedTeachers() {
		return employedTeachers;
	}

}
