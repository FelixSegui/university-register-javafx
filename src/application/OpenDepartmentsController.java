package application;

import java.net.URL;
import java.util.ResourceBundle;

import Klasser.BankAccount;
import Klasser.Person;
import Klasser.PersonRegister;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class OpenDepartmentsController implements Initializable {

	@Override
	public void initialize(URL url, ResourceBundle resouceBundle) { 
		}
PersonRegister people = new PersonRegister();
	
	

	
	private ObservableList<Department> departments = FXCollections.observableArrayList();
	
	private ObservableList<Departmentdata> Departmnetdata = FXCollections.observableArrayList();
	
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
}
	
	
	
	

public void initialize() {
	
	//Add person button
	@FXML
	private void buttonDepartmentAddClick(ActionEvent event) {
		String name = textFieldName.getText();
		String adress = textFieldAdress.getText();
		String budgetasString = textFieldbudget.getText();
		
		double budget = Integer.parseInt(budgetAsString);
		
		try {
			Department newDepartment = new Person(name, adress, budget);
			DepartmentData.add(newDepartment);
			
			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setContentText("Department successfully added");
			alert.showAndWait();
	
		} catch (Exception e) {
			e.printStackTrace();
			Alert alert1 = new Alert(Alert.AlertType.INFORMATION);
			alert1.setContentText("Error: please contact IT");
			alert1.showAndWait();
	
		}
	}
	
	//Persons table
	columnName.setCellValueFactory(new PropertyValueFactory<Department, String> ("name"));

	columnAddress.setCellValueFactory(new PropertyValueFactory<Department, String> ("address"));
	
	columnBudget.setCellValueFactory(new PropertyValueFactory<Department, Integer> ("budget"));
	
	tableViewDepartment.setItems(departmentData);
	//PersonData är fel
	
	tableViewDepartment.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
		if(newSelection != null) {
			Department selectedDepartment = tableViewDepartment.getSelectionModel().getSelectedItem();
				textFieldName.setText(selectedDepartment.getName());
				textFieldAddress.setText(selectedDepartment.getAddres());
				
				int departmentBudgetAsInt = selectedDepartment.getBudget();
				String departmentBudgetAsString = String.valueOf(departmentBudgetAsInt);
				textFieldBudget.setText(departmentBudgetAsString);
				
			}
	});
