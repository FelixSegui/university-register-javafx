package application;

import java.net.URL;
import java.util.ResourceBundle;


import classes.Department;
import classes.DepartmentRegister;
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
import javafx.fxml.Initializable;

import javafx.fxml.Initializable;

public class OpenDepartmentsController implements Initializable {

	@Override
	public void initialize(URL url, ResourceBundle resouceBundle) { 
		}
	
	
	private ObservableList<Department> departments = FXCollections.observableArrayList();
	
	DepartmentRegister departments = new DepartmentRegister();
	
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
	
	
	
	


	
	//Add person button
	@FXML
	private void buttonDepartmentAddClick(ActionEvent event) {
		String name = textFieldName.getText();
		String adress = textFieldAdress.getText();
		String budgetasString = textFieldbudget.getText();
		
		double budget = Integer.parseInt(budgetAsString);
		
		try {
			Department newDepartment = new Department(name, adress, budget);
			departments.add(newDepartment);
			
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
	
	tableViewDepartment.setItems(departments);
	
	
	//PersonData är fel
	
	tableViewDepartment.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
		if(newSelection != null) {
			Department departments = tableViewDepartment.getSelectionModel().getSelectedItem();
				textFieldName.setText(selecteddepartments.getName());
				textFieldAddress.setText(departments.getAddres());
				
				int departmentBudgetAsInt = selectedDepartment.getBudget();
				String departmentBudgetAsString = String.valueOf(departmentBudgetAsInt);
				textFieldBudget.setText(departmentBudgetAsString);
				
			}
	});
	
	
	//Add department button
			@FXML
			private void buttonDepartmentAdd_Click(ActionEvent event) {
				String accountNumber = textFieldDepartmentAddName.getText();
				String balanceAsString = textFieldDepartmentAddBudget.getText();
				Department selectedPerson = comboBoxTest.getSelectionModel().getSelectedItem();
				//Person tmpPerson = people.findPerson(balanceAsString)
				
				double budget = Double.parseDouble(budgetAsString);
				
				if (selectedPerson != null) {

				
				
				
					} else {
					selectedDepartment newDepartment = new Department(name, adress, budget);
					setDepartment.addDepartment(newDepartment);
					newDepartment.setDepartmnet(selectedDepartment);
					bankAccountdata.add(newAccount);
					}
				} else {
					Alert alert = new Alert(Alert.AlertType.INFORMATION);
					alert.setContentText("No Department selected");
					alert.showAndWait();
				}
				tableViewBankAccount.refresh();
		}
		//Remove department button
			@FXML
			private void buttonDepartmentRemove_Click(ActionEvent event) {
				Department departmentToRemove = tableViewDepartment.getSelectionModel().getSelectedItem();
				departments.remove(accountToRemove);
			
				tableViewPerson.refresh();
		}
			
			//Add person button
			@FXML
			private void buttonDepartmentAdd_Click(ActionEvent event) {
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
	}

