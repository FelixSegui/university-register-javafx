package application;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.UUID;

import classes.Course;
import classes.CourseRegister;
import classes.Department;
import classes.DepartmentRegister;
import classes.Teacher;
import classes.TeacherRegister;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class OpenTeachersController implements Initializable {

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

		TeacherRegister teachers = new TeacherRegister();

		columnTeacherName.setCellValueFactory(new PropertyValueFactory<Teacher, String>("Name"));
		columnTeacherID.setCellValueFactory(new PropertyValueFactory<Teacher, String>("ID"));
		columnTeacherTitle.setCellValueFactory(new PropertyValueFactory<Teacher, String>("Title"));
		columnTeacherAddress.setCellValueFactory(new PropertyValueFactory<Teacher, String>("Address"));
		columnTeacherHourlySalary.setCellValueFactory(new PropertyValueFactory<Teacher, Double>("Hourly salary"));
		tableViewTeachers.setItems(teachers.getListOfTeachers());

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

	@FXML
	private void buttonAddTeacher_Click(ActionEvent actionEvent) {
		String TeacherName = textFieldTeacherName.getText();
		String TeacherEmployeeID = textFieldTeacherEmployeeID.getText();
		String TeacherAddress = textFieldTeacherAddress.getText();
		String TeacherTitle = comboBoxTeacherTitle.getSelectionModel().getSelectedItem();

		String hourlySalaryAsString = textFieldTeacherHourlySalary.getText();
		double hourlySalary = Double.parseDouble(hourlySalaryAsString);

		tableViewTeachers.refresh();

		// ComboBox Title

		comboBoxTeacherTitle.getItems().addAll("Lecturer", "Assistant Professor", "Associate Professor", "Professor");

		// ComboBox Department

		DepartmentRegister departments = new DepartmentRegister();
		departments.departments();

		comboBoxTeacherDepartment.setItems(departments.getListOfDepartments());

	}
}
