package application;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import classes.Course;
import classes.Teacher;
import classes.TeacherRegister;
import classes.CourseRegister;
import classes.Department;
import classes.DepartmentRegister;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;

public class OpenController {

	//Hur ska vi göra för att hitta listorna med vår dummyData i vår controller utan att deklarera den datan här
	
	private TeacherRegister teacherRegister;
	private CourseRegister courseRegister;
	private DepartmentRegister departmentRegister;


	
	
	// ---------------"Manage Courses tab" in Scene Builder------------------
	@FXML
	private TableView<Course> tableViewCourses;

	@FXML
	private TableColumn<Course, String> columnCourseName;

	@FXML
	private TableColumn<Course, String> columnCourseCode;

	@FXML
	private TableColumn<Course, Double> columnCourseCredits;

	@FXML
	private TableColumn<Course, String> columnCourseLevel;

	@FXML
	private TextField textFieldCourseName;

	@FXML
	private TextField textFieldCourseCode;

	@FXML
	private TextField textFieldCourseCredits;

	@FXML
	private ComboBox<String> comboBoxCourseLevel;

	@FXML
	private ComboBox<Teacher> comboBoxResponsibleTeacher;

	@FXML
	private ComboBox<Course> comboBoxGetInformationAboutCourse;

		@FXML
	private TextArea textAreaInformationAboutCourse;
	

	// -------------"Manage Teachers Tab" in Scene Builder-------------------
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
	private TableColumn<Teacher, Department> columnTeacherDepartment;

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
	private ComboBox<Department> comboBoxTeacherBelongsToDepartment;

	// ----------------"Manage Departments tab" in Scene Builder-----------------
	@FXML
	private TableView<Department> tableViewDepartments;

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
	
	// -------------------------------Tab Course (buttons)-------------------------------

	
	// Add course button
		@FXML
		private void buttonAddCourse_Click(ActionEvent actionEvent) {
			String courseName = textFieldCourseName.getText();
			String courseCode = textFieldCourseCode.getText();
			String courseLevel = comboBoxCourseLevel.getSelectionModel().getSelectedItem();
			String creditsAsString = textFieldCourseCredits.getText();
			double creditsAsDouble = Double.parseDouble(creditsAsString);

			Course newCourse = new Course(courseCode, courseName, creditsAsDouble, courseLevel);
			courseRegister.getListOfCourses().add(newCourse);
			tableViewCourses.refresh();
		}

		@FXML
		private void buttonUpdateCourse_Click(ActionEvent actionEvent) {
			String courseCode = textFieldCourseCode.getText();
			String courseName = textFieldCourseName.getText();
			String creditsAsString = textFieldCourseCredits.getText();
			double creditsAsDouble = Double.parseDouble(creditsAsString);
			String courseLevel = comboBoxCourseLevel.getSelectionModel().getSelectedItem();
		//	Teacher responsibleTeacher = comboBoxCourseLevel.getSelectionModel().getSelectedItem();

			// Vet ej hur man gör för att kunna välja en Teacher i Combo Box

		//	courses.updateCourse(courseCode, courseName, creditsAsDouble, courseLevel, responsibleTeacher);
			// comboBoxTeacherTitle.getSelectionModel().getSelectedItem();

		}

		// -----------------------------Tab Teacher (Buttons)-----------------------------

		// get information about list of teachers in text area after choosing department
		// in combo box
		/*
		 * comboBoxTeacherBelongsToDepartment.getSelectionModel().selectedItemProperty().
		 * addListener((obs, oldSelection, newSelection) -> { if(newSelection != null) {
		 * Department selectedDepartment =
		 * comboBoxTeacherBelongsToDepartment.getSelectionModel().selectedItemProperty();
		 * textAreaTeacherInformation.setText(selectedDepartment.
		 * getListOfTeachersAtDepartment());
		 * 
		 * } });
		 * 
		 */

		@FXML
		private void buttonAddTeacher_Click(ActionEvent actionEvent) {
			String teacherName = textFieldTeacherName.getText();
			String teacherEmployeeID = textFieldTeacherEmployeeID.getText();
			String teacherAddress = textFieldTeacherAddress.getText();
			String teacherTitle = comboBoxTeacherTitle.getSelectionModel().getSelectedItem();
			String hourlySalaryAsString = textFieldTeacherHourlySalary.getText();
			double hourlySalary = Double.parseDouble(hourlySalaryAsString);
			Department departments = comboBoxTeacherBelongsToDepartment.getSelectionModel().getSelectedItem();

			Teacher newTeacher = new Teacher(teacherName, teacherEmployeeID, teacherAddress, teacherTitle, hourlySalary,
					departments);
			teacherRegister.getListOfTeachers().add(newTeacher);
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

			teacherRegister.updateTeacher(teacherName, teacherEmployeeID, teacherAddress, teacherTitle,
					teacherHourlySalaryAsDouble);

		}

		// -----------------------------Tab Department (Buttons)-----------------------------
		private void buttonAddDepartment_Click(ActionEvent event) {
			String departmentName = textFieldDepartmentName.getText();
			String departmentAddress = textFieldDepartmentAddress.getText();
			String deparmentBudgetAsString = textFieldDepartmentBudget.getText();
			int departmentBudgetAsInt = Integer.parseInt(deparmentBudgetAsString);

			Department newDepartment = new Department(departmentName, departmentAddress, departmentBudgetAsInt);
			departmentRegister.getListOfDepartments().add(newDepartment);
			tableViewDepartments.refresh();

		}

	
	
	
	
	
	public void setTeacherRegister(TeacherRegister teacherRegister) {
		this.teacherRegister = teacherRegister;
	}
		public void setCourseRegister(CourseRegister courseRegister) {
			this.courseRegister = courseRegister;
	}
		
		public void setDepartmentRegister(DepartmentRegister departmentRegister) {
			this.departmentRegister = departmentRegister;
		}

	
	// -----------------------------controllers-------------------------------

	
	public void initializeApa() {
		
		

		// Courses table view   
		columnCourseName.setCellValueFactory(new PropertyValueFactory<Course, String>("name"));
		columnCourseCode.setCellValueFactory(new PropertyValueFactory<Course, String>("courseCode"));
		columnCourseCredits.setCellValueFactory(new PropertyValueFactory<Course, Double>("credits"));
		columnCourseLevel.setCellValueFactory(new PropertyValueFactory<Course, String>("level"));
		tableViewCourses.setItems(courseRegister.getListOfCourses());

		// Teacher table view
		columnTeacherName.setCellValueFactory(new PropertyValueFactory<Teacher, String>("name"));
		columnTeacherID.setCellValueFactory(new PropertyValueFactory<Teacher, String>("employeeID"));
		columnTeacherTitle.setCellValueFactory(new PropertyValueFactory<Teacher, String>("title"));
		columnTeacherAddress.setCellValueFactory(new PropertyValueFactory<Teacher, String>("address"));
		columnTeacherHourlySalary.setCellValueFactory(new PropertyValueFactory<Teacher, Double>("hourlySalary"));
		columnTeacherDepartment.setCellValueFactory(new PropertyValueFactory<Teacher, Department>("department"));
		tableViewTeachers.setItems(teacherRegister.getListOfTeachers());

		// Department table view
		columnDepartmentName.setCellValueFactory(new PropertyValueFactory<Department, String>("name"));
		columnDepartmentAddress.setCellValueFactory(new PropertyValueFactory<Department, String>("address"));
		columnDepartmentBudget.setCellValueFactory(new PropertyValueFactory<Department, Integer>("budget"));
		tableViewDepartments.setItems(departmentRegister.getListOfDepartments());

		// -------------------------------Tab Course-------------------------------

		// Create list of levels in ComboBox in tab Course
		comboBoxCourseLevel.getItems().addAll("First Cycle", "Second Cycle", "Third Cycle");

		// Create list of teachers in ComboBox in tab Course
		comboBoxResponsibleTeacher.setItems(teacherRegister.getListOfTeachers());

		// Create list of courses in comboBox in tab Course

		 comboBoxGetInformationAboutCourse.setItems(courseRegister.getListOfCourses());

		
		/*
		
		// Add information about course in textArea when a course is chosen

		comboBoxGetInformationAboutCourse.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldSelection, newSelection) -> {
					if (newSelection != null) {
						textAreaInformationAboutCourse.setText(newSelection.getTeachersAtCourse().toString());

					}
				}

				);

		*/
		
		
		
		// Select teacher in Table view and get information in text fields
		tableViewCourses.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
			if (newSelection != null) {
				Course selectedCourse = tableViewCourses.getSelectionModel().getSelectedItem();
				textFieldCourseName.setText(selectedCourse.getName());
				textFieldCourseCode.setText(selectedCourse.getCourseCode());
				double courseCreditsAsDouble = selectedCourse.getCourseCredits();
				String courseCreditsAsString = String.valueOf(courseCreditsAsDouble);
				textFieldCourseCredits.setText(courseCreditsAsString);

			}

		});

		// -----------------------------Tab Teacher-----------------------------

		// Create list of departments in ComboBox in tab teachers
		// comboBoxTeacherBelongsToDepartment.setItems(departments.getListOfDepartments());

		// Create list of Titles in ComboBox
		comboBoxTeacherTitle.getItems().addAll("Lecturer", "Assistant Professor", "Associate Professor", "Professor");

		// Select teacher in Table view and get information in text fields
		tableViewTeachers.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
			if (newSelection != null) {
				Teacher selectedTeacher = tableViewTeachers.getSelectionModel().getSelectedItem();
				textFieldTeacherEmployeeID.setText(selectedTeacher.getEmployeeID());
				textFieldTeacherName.setText(selectedTeacher.getName());
				textFieldTeacherAddress.setText(selectedTeacher.getAddress());
				double teacherSalaryAsDouble = selectedTeacher.getHourlySalary();
				String teacherSalaryAsString = String.valueOf(teacherSalaryAsDouble);
				textFieldTeacherHourlySalary.setText(teacherSalaryAsString);

				// comboBoxTeacherTitle.setItems(selectedTeacher.getTitle());

			}
		});

	}

	
}
