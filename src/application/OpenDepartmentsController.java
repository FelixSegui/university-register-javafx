package application;

import java.net.URL;
import java.util.ResourceBundle;

import classes.Course;
import classes.Department;
import classes.DepartmentRegister;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.fxml.Initializable;


public class OpenDepartmentsController implements Initializable {


	//Departments tableview
	@FXML
	private TableView<Department> tableViewDepartment;
	
	@FXML
	private TableColumn<Department, String> columnAddress;
	
	@FXML
	private TableColumn<Department, String> columnName;
	
	@FXML
	private TableColumn<Department, Integer> columnBudget;
	
	@FXML
	private TextField textFieldAddress;
	
	@FXML
	private TextField textFieldName;
	
	@FXML
	private TextField textFieldBudget;
	
	@Override
	public void initialize(URL url, ResourceBundle resouceBundle) { 
		

	
//TableView Departments




		DepartmentRegister d21 = new DepartmentRegister();
		
		
		
		columnDepartmentName.setCellValueFactory(new PropertyValueFactory<Course, String> ("name"));
		columnDepartmentAddress.setCellValueFactory(new PropertyValueFactory<Course, String> ("address"));
		columnDepartmentBudget.setCellValueFactory(new PropertyValueFactory<Course, Integer> ("budget"));
		
		
		tableViewDepartments.setItems(c21.getListOfDepartments());
	
	
	}
		
	private void buttonDepartmentAdd_Click(ActionEvent event) {
		String departmentName = textFieldDepartmentNameAdd.getText();
		String departmentAddress = textFieldDepartmentAddressAdd.getText();
		String deparmentBudgetAsString = textFieldDepartmentBudgetAdd.getText();
		
	}
}
		
	
		
		
		