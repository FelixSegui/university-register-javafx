package classes;



import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class DepartmentRegister {

	private ObservableList<Department> listOfDepartments = FXCollections.observableArrayList();

	public void DepartmentRegrister() {

		listOfDepartments.add(new Department("dep1", "add1", 200000));
		listOfDepartments.add(new Department("dep2", "add2", 200000));
		listOfDepartments.add(new Department("dep3", "add3", 200000));
		
	

	}


	// Getters and setters
	public ObservableList<Department> getListOfDepartments() {
		return listOfDepartments;
	}

	public void setListOfDepartments(ObservableList<Department> listOfDepartments) {
		this.listOfDepartments = listOfDepartments;
	}

	// Methods
	public void createDepartment(Department department) {
		this.listOfDepartments.add(department);
	}

	public void deleteDepartment(Department department) {
		this.listOfDepartments.remove(department);
	}

	public void readDepartment() {

	}

	public void updateDepartment() {

	}
}

		
