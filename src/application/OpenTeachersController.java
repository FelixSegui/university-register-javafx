package application;

import java.awt.TextArea;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.UUID;

import classes.Course;
import classes.CourseRegister;
import classes.Department;
import classes.DepartmentRegister;
import classes.Teacher;
import classes.TeacherRegister;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class OpenTeachersController implements Initializable {

	// Ändra till teacherRegister
	TeacherRegister teachers = new TeacherRegister();

	DepartmentRegister departments = new DepartmentRegister();

	@FXML
	private TableView<Teacher> tableViewTeachers;

	@FXML
	private TableColumn<Teacher, String> columnTeacherName;

	@FXML
	private TableColumn<Teacher, String> columnTeacherID;

	@FXML
	private TableColumn<Teacher, String> columnTeacherTitle;

	@FXML
	private TableColumn<Teacher, String> columnTeacherAddress;

	@FXML
	private TableColumn<Teacher, Double> columnTeacherHourlySalary;

	@FXML
	private TextField textFieldTeacherName;

	@FXML
	private TextField textFieldTeacherEmployeeID;

	@FXML
	private TextField textFieldTeacherAddress;

	@FXML
	private TextField textFieldTeacherHourlySalary;

	@FXML
	private ComboBox<String> comboBoxTeacherTitle;

	@FXML
	private ComboBox<Department> comboBoxTeacherDepartment;

	@Override
	public void initialize(URL url, ResourceBundle resouceBundle) {

		// Teacher table
		columnTeacherName.setCellValueFactory(new PropertyValueFactory<Teacher, String>("Name"));
		columnTeacherID.setCellValueFactory(new PropertyValueFactory<Teacher, String>("ID"));
		columnTeacherTitle.setCellValueFactory(new PropertyValueFactory<Teacher, String>("Title"));
		columnTeacherAddress.setCellValueFactory(new PropertyValueFactory<Teacher, String>("Address"));
		columnTeacherHourlySalary.setCellValueFactory(new PropertyValueFactory<Teacher, Double>("Hourly salary"));
		tableViewTeachers.setItems(teachers.getListOfTeachers());

		// Create list of Titles in ComboBox
		comboBoxTeacherTitle.getItems().addAll("Lecturer", "Assistant Professor", "Associate Professor", "Professor");

		// Create list of departments in ComboBox
		departments.departments();
		comboBoxTeacherDepartment.setItems(departments.getListOfDepartments());

		// get information about list of teachers in text area after choosing department
		// in combo box
		/*
		 * comboBoxTeacherDepartment.getSelectionModel().selectedItemProperty().
		 * addListener((obs, oldSelection, newSelection) -> { if(newSelection != null) {
		 * Department selectedDepartment =
		 * comboBoxTeacherDepartment.getSelectionModel().selectedItemProperty();
		 * textAreaTeacherInformation.setText(selectedDepartment.
		 * getListOfTeachersAtDepartment());
		 * 
		 * } });
		 * 
		 */

		// Select teacher in Table view and get information in text fields
		tableViewTeachers.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
			if (newSelection != null) {
				Teacher selectedTeacher = tableViewTeachers.getSelectionModel().getSelectedItem();
				textFieldTeacherEmployeeID.setText(selectedTeacher.getEmployeeID());
				textFieldTeacherName.setText(selectedTeacher.getName());
				textFieldTeacherAddress.setText(selectedTeacher.getAddress());

				double teacherSalaryAsDouble = selectedTeacher.getHourlySalery();
				String teacherSalaryAsString = String.valueOf(teacherSalaryAsDouble);
				textFieldTeacherHourlySalary.setText(teacherSalaryAsString);

				// comboBoxTeacherTitle.setItems(selectedTeacher.getTitle());

			}
		});

	}

	@FXML
	private void buttonAddTeacher_Click(ActionEvent actionEvent) {
		String teacherName = textFieldTeacherName.getText();
		String teacherEmployeeID = textFieldTeacherEmployeeID.getText();
		String teacherAddress = textFieldTeacherAddress.getText();
		String teacherTitle = comboBoxTeacherTitle.getSelectionModel().getSelectedItem();

		String hourlySalaryAsString = textFieldTeacherHourlySalary.getText();
		double hourlySalary = Double.parseDouble(hourlySalaryAsString);

		Department departments = comboBoxTeacherDepartment.getSelectionModel().getSelectedItem();

		Teacher newTeacher = new Teacher(teacherName, teacherEmployeeID, teacherAddress, teacherTitle, hourlySalary,
				departments);

		teachers.getListOfTeachers().add(newTeacher);

		tableViewTeachers.refresh();

	}

	// Update Teacher button
	@FXML
	private void buttonUpdateTeacher_Click(ActionEvent actionEvent) {
		String teacherName = textFieldTeacherName.getText();
		String teacherEmployeeID = textFieldTeacherEmployeeID.getText();
		String teacherAddress = textFieldTeacherAddress.getText();
		String teacherTitle = comboBoxTeacherTitle.getSelectionModel().getSelectedItem();
		
		String teacherHourlySalaryAsString = textFieldTeacherHourlySalary.getText();
		double teacherHourlySalaryAsDouble = Double.parseDouble(teacherHourlySalaryAsString);
		// comboBoxTeacherTitle.getSelectionModel().getSelectedItem();

		teachers.updateTeacher(teacherName, teacherEmployeeID, teacherAddress, teacherTitle, teacherHourlySalaryAsDouble);


		
		
	}

	@FXML
	private void buttonUpdateCourse_Click(ActionEvent actionEvent) {
		String courseCode;
		String name;
		double credits;
		String level;

	}

}
