package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

public class DepartmentRegister {

	private ObservableList<Department> listOfDepartments = FXCollections.observableArrayList();

	// Getters
	public ObservableList<Department> getListOfDepartments() {
		return listOfDepartments;
	}

	// Methods
	public void addDepartment(Department department) {
		this.listOfDepartments.add(department);
	}

	public void deleteDepartment(Department department) {
		this.listOfDepartments.remove(department);
	}

	public Department findDepartmentByDepartmentName(String name) {
		for (Department tmpDepartment : listOfDepartments) {
			if (tmpDepartment.getName().equals(name)) {
				return tmpDepartment;

			}
		}
		return null;

	}
	

	public void updateDepartment(String name, String address, double budget) {
		Department department = findDepartmentByDepartmentName(name);
		department.setAddress(address);
		department.setBudget(budget);

	}
	
	public int calculateTotalCostsForAllDepartments(Department department) {
		int costsForDepartment = 0;
		for (Department tmpDepartment: listOfDepartments) {
			costsForDepartment += tmpDepartment.calculateTotalCostsForDepartment(department);
		}
		return costsForDepartment;
	}
	



}
