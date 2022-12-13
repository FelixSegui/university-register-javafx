package classes;


import classes.Person;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

public class DepartmentRegister {

	private ObservableList<Department> departments = FXCollections.observableArrayList();

	public void departments() {
		departments.add(new Department("Department ofEconomics ", "finagatan 1 ", 200000));
		departments.add(new Department("Department of Mathamatics ", "finagatan 2 ", 200000));
		departments.add(new Department("Department of Physics", "finagatan3 3", 200000);
	
		
		departments.add(Department);
		departments.add(Department);
		departments.add(Department);

	}


	// Methods
	public void creatDepartment(Department department) {
		this.departments.add(department);
	}

	public void readDepartment() {

	}

	public void updateDepartment() {

	}

	public void deleteDepartment(Department department) {
		this.departments.remove(department);
	}
	
	
		
