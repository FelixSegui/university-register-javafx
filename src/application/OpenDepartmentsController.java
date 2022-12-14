package application;

import java.net.URL;
import java.util.ResourceBundle;

<<<<<<< Updated upstream
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
=======
import Klasser.BankAccount;
import Klasser.Person;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
>>>>>>> Stashed changes
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import classes.Course;
import classes.Teacher;
import classes.Department;
import classes.DepartmentRegister;
import classes.CourseRegister;
import classes.TeacherRegister;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;


public class OpenDepartmentsController implements Initializable {
	
	

	//Departments tableview
	@FXML
	private TableView<Department> tableViewDepartment;
	
	@FXML
	private TableColumn<Department, String> columnDepartmentAddress;
	
	@FXML
	private TableColumn<Department, String> columnDepartmentName;
	
	@FXML
	private TableColumn<Department, Integer> columnDepartmentBudget;
	
	@FXML
	private TextField textFieldDepartmentAddress;
	
	@FXML
	private TextField textFieldDepartmentName;
	
	@FXML
	private TextField textFieldDepartmentBudget;
	
	@FXML
	private Button buttonDepartmentRemove;
	
	@FXML
	private Button buttonDepartmentAdd;
	
	@FXML
	private Button buttonDepartmentUpdate;
	
	@FXML
	private Button buttonDepartmentRead;
	
	@Override
	
	public void initialize(URL url, ResourceBundle resouceBundle) { 

	
//TableView Departments




		DepartmentRegister d21 = new DepartmentRegister();
		
		
		
		
		
		
		tableViewDepartment.setItems(d21.getListOfDepartments());
	
	
	}
	//Add Department button
<<<<<<< Updated upstream
	//@FXML
=======
	//Add account button
		@FXML
		private void buttonDepartmentAdd_Click(ActionEvent event) {
			String Departmentname = textFieldDepartmentName.getText();
			String Departmentaddress = textFieldDepartmentAddress.getText(;
			double Departmentbudget = textFieldDepartmentBudget.getText();
			Dep selectedPerson = comboBoxTest.getSelectionModel().getSelectedItem();
			
			
			double balance = Double.parseDouble(budgetAsString);
			
			if (selectedPerson != null) {
				if(selectedPerson.getAge() < 18) {
					Alert alert = new Alert (Alert.AlertType.INFORMATION);
					alert.setContentText("You need to be 18 to create a bank account");
					alert.showAndWait();
					return;
				}
				
			} else {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("No account selected");
				alert.showAndWait();
			}
			tableViewDepartment.refresh();
		}
>>>>>>> Stashed changes
	
		

	//Remove Department button
		@FXML
		private void buttonDepartmentRemove_Click(ActionEvent event) {
			Department departmentRemove = tableViewDepartment.getSelectionModel().getSelectedItem();
			Department.remove(departmentRemove);
			
			tableViewDepartment.refresh();
		}
	//Update Department button
	//Read Department button
}