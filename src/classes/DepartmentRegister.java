package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DepartmentRegister {

	private ObservableList<Department> listOfDepartments = FXCollections.observableArrayList();

	public void departments() {

		Department economicDepartment = new Department("Economics ", "finagatan2 ", 200000);
		listOfDepartments.add(economicDepartment);

		Department technologicalDepartment = new Department("Technical ", "finagatan2 ", 200000);
		listOfDepartments.add(technologicalDepartment);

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
