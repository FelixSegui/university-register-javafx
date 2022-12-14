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
		for(Department tmpDepartment : listOfDepartments) {
			if(tmpDepartment.getName().equals(name){
				
			
				
			}

	}

	public void updateDepartment() {

	}

	
}
