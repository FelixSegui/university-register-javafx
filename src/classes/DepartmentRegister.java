package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DepartmentRegister {

	private ObservableList<Department> departments = FXCollections.observableArrayList();

	public void departments(String name, String ) {
		
	}
	
	
	//Methods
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
	
}
