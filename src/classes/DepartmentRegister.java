package classes;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

public class DepartmentRegister {

	private ObservableList<Department> listOfDepartments = FXCollections.observableArrayList();

	public void departments() {

		Department economicDepartment = new Department("Economic Department", "Finavägen 2", 150000);
		Department technologicalDepartment = new Department("Technological Department", "Coolavägen 23", 200000);
		Department MathematicalDepartment = new Department("Mathematical Department", "Supervägen 21", 80000);
		
		
		listOfDepartments.add(technologicalDepartment);
		listOfDepartments.add(economicDepartment);
		listOfDepartments.add(MathematicalDepartment);
		
		
	}

	
	public ObservableList<Department> getListOfDepartments() {
		return listOfDepartments;
	}



	// Methods
	public void creatDepartment(Department department) {
		this.listOfDepartments.add(department);
	}

	public void readDepartment() {

	}

	public void updateDepartment() {

	}

	public void deleteDepartment(Department department) {
		this.listOfDepartments.remove(department);
	}
}
	
	
		
