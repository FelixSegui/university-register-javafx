package application;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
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

	private TeacherRegister teacherRegister;
	private CourseRegister courseRegister;

	private DepartmentRegister departmentRegister;
	// var tvungen att göra en ny. Hittade ingen annan lösning på att ge en kurs
	// lärare
//	private Teacher courseTaughtByTeachers;
//	private Course teachersAtCourse;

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
	private TableColumn<Course, Teacher> columnCourseResponsibleTeacher;

	@FXML
	private TextField textFieldCourseName;

	@FXML
	private TextField textFieldCourseCredits;

	@FXML
	private ListView<Teacher> listViewTeachersAtCourse;

	@FXML
	private ListView<Teacher> listViewTeachersInTabCourse;

	@FXML
	private ComboBox<String> comboBoxCourseLevel;

	@FXML
	private ComboBox<Teacher> comboBoxResponsibleTeacher;

	// Namn??
	@FXML
	private ComboBox<String> comboBoxOptionsManageCourse;

//	@FXML
//	private ComboBox<Teacher> comboBoxTeacherTeachingCourse;

//	information i denna ersätts med förlängd tableView
//	@FXML
//	private TextArea textAreaInformationAboutCourse;

	// Namn
	@FXML
	private TextArea textAreaCourseOptionGuide;

	@FXML
	private Button buttonAddCourse;

	@FXML
	private Button buttonUpdateCourse;

	@FXML
	private Button buttonRemoveCourse;

	@FXML
	private Button buttonAssignTeacherToCourse;

	@FXML
	private Label labelCourseName;

	@FXML
	private Label labelCourseCredits;

	@FXML
	private Label labelCourseLevel;

	@FXML
	private Label labelCourseResponsibleTeacher;

	@FXML
	private Label labelTeachersAtCourse;

	@FXML
	private Label labelAssignTeacherToCourse;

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
	private TextField textFieldTeacherAddress;

	@FXML
	private TextField textFieldTeacherHourlySalary;

	@FXML
	private TextField textFieldEmployeeID;

	@FXML
	private TextArea textAreaTeacherOptionGuide;

	@FXML
	private ComboBox<String> comboBoxTeacherTitle;

	@FXML
	private ComboBox<Department> comboBoxTeacherDepartment;

	@FXML
	private ComboBox<String> comboBoxOptionsManageTeacher;

	@FXML
	private Label labelTeacherFullName;

	@FXML
	private Label labelTeacherAddress;

	@FXML
	private Label labelTeacherHourlySalary;

	@FXML
	private Label labelTeacherTitle;

	@FXML
	private Label labelTeacherDepartment;

	@FXML
	private Label labelTeacherIDCannotBeChanged;

	@FXML
	private Button buttonAddTeacher;

	@FXML
	private Button buttonUpdateTeacher;

	@FXML
	private Button buttonRemoveTeacher;

	// ----------------"Manage Departments tab" in Scene Builder-----------------
	
	@FXML
	private  Label labelDepartmentName;
	
	@FXML
	private  Label labelDepartmentAddress;
	
	@FXML
	private  Label labelDepartmentBudget;
	
	@FXML
	private  Label labelDepartmentDepartments;
	
	@FXML
	private  Label labelDepartmentListOfTeachersAtDepartment;
	
	@FXML
	private  Button buttonCreateDepartment;

	@FXML
	private  Button buttonUpdateDepartment;

	@FXML
	private  Button buttonDeleteDepartment;

	@FXML
	private TableView<Department> tableViewDepartments;

	@FXML
	private TableColumn<Department, String> columnDepartmentAddress;

	@FXML
	private TableColumn<Department, String> columnDepartmentName;

	@FXML
	private TableColumn<Department, Double> columnDepartmentBudget;
	
	@FXML
	private ComboBox<String> comboBoxOptionsManageDepartment;

	@FXML
	private TextField textFieldDepartmentAddress;

	@FXML
	private TextField textFieldDepartmentName;

	@FXML
	private TextField textFieldDepartmentBudget;
	/*
	 * @FXML private TextArea textAreaInfomrationAboutDepartment;
	 */
	@FXML
	private ListView<Teacher> listViewInformationAboutDepartment;

	// ----------------"Manage teaching hours" in Scene Builder-------------------

	@FXML
	private ComboBox<Teacher> comboBoxTeacherManageTeachingHours;

	@FXML
	private ComboBox<Course> comboBoxCourseManageTeachingHours;

	@FXML
	private TextArea textAreaManageTeachingHours;

	@FXML
	private TextField textFieldManageTeachingHours;
	
	@FXML
	private ListView<Teacher> listViewTeacherManageTeachingHours;

	// ----------------------------Tab Course(buttons)----------------------------

	// Add course button
	@FXML
	private void buttonAddCourse_Click(ActionEvent actionEvent) {
		String courseName = textFieldCourseName.getText();
	
		String courseLevel = comboBoxCourseLevel.getSelectionModel().getSelectedItem();
		String courseCreditsAsString = textFieldCourseCredits.getText();
//Lägg till try här för att sen kunna catch att man inte kan skriva i bokstäver
		double courseCreditsAsDouble = Double.parseDouble(courseCreditsAsString);
		Teacher responsibleTeacher = comboBoxResponsibleTeacher.getSelectionModel().getSelectedItem();

		if (courseCreditsAsDouble < 0) {
			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setContentText("Course credits can not be a negative value!");
			alert.showAndWait();
		
		} else {
		Course newCourse = new Course(courseName, courseCreditsAsDouble, courseLevel, responsibleTeacher);
		responsibleTeacher.addTeachingCourse(newCourse);
		newCourse.setResponsibleTeacher(responsibleTeacher);
		courseRegister.getListOfCourses().add(newCourse);

		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setContentText(courseName + " has been added with course code " + newCourse.getCourseCode());
		alert.showAndWait();
		
		textFieldCourseName.clear();
		textFieldCourseCredits.clear();
		comboBoxCourseLevel.setValue(null);
		comboBoxResponsibleTeacher.setValue(null);

		listViewTeachersInTabCourse.refresh();
		listViewTeachersAtCourse.refresh();
		tableViewTeachers.refresh();
		listViewInformationAboutDepartment.refresh();
		
		tableViewCourses.refresh();
		}
	}

	// Update course button
	@FXML
	private void buttonUpdateCourse_Click(ActionEvent actionEvent) {
		//String courseCode = ;
		String courseName = textFieldCourseName.getText();
		String courseCreditsAsString = textFieldCourseCredits.getText();
		double courseCreditsAsDouble = Double.parseDouble(courseCreditsAsString);
		String courseLevel = comboBoxCourseLevel.getSelectionModel().getSelectedItem();
		Teacher responsibleTeacher = comboBoxResponsibleTeacher.getSelectionModel().getSelectedItem();

		//courseRegister.updateCourse(courseCode, courseName, courseCreditsAsDouble, courseLevel, responsibleTeacher);

		tableViewCourses.refresh();

	}

	@FXML
	private void buttonRemoveCourse_Click(ActionEvent actionEvent) {
		Course courseToRemove = tableViewCourses.getSelectionModel().getSelectedItem();
		courseRegister.deleteCourse(courseToRemove);

		tableViewCourses.refresh();

	} 

	@FXML
	private void buttonAssignTeacherToCourse_CLick(ActionEvent actionEvent) {

		Teacher teacherAtCourse = listViewTeachersInTabCourse.getSelectionModel().getSelectedItem();
		if (teacherAtCourse != null) {

			Course tmpCourse = tableViewCourses.getSelectionModel().getSelectedItem();
			teacherAtCourse.addTeachingCourse(tmpCourse);
			tmpCourse.getTeachersAtCourse().add(teacherAtCourse);

			listViewTeachersInTabCourse.refresh();
			listViewTeachersAtCourse.refresh();

		}

	}

	// --------------------------Tab Teacher(Buttons)-------------------------

	@FXML
	private void buttonAddTeacher_Click(ActionEvent actionEvent) {
		
		String teacherName = textFieldTeacherName.getText();
		String teacherAddress = textFieldTeacherAddress.getText();
		String teacherTitle = comboBoxTeacherTitle.getSelectionModel().getSelectedItem();
		String hourlySalaryAsString = textFieldTeacherHourlySalary.getText();
		double hourlySalary = Double.parseDouble(hourlySalaryAsString);
		Department department = comboBoxTeacherDepartment.getSelectionModel().getSelectedItem();
	
		
		try {
			if (teacherName.contains(" ") == false) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("Please fill in first and last name.");
				alert.showAndWait();
				
			} else if (hourlySalary < 0) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("Hourly salary can not be negative!");
				alert.showAndWait();
				
			} else if (textFieldTeacherAddress.getText().trim().isEmpty()) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("Address can not be left blank, please fill it in.");
				alert.showAndWait();
				
			} else if (textFieldTeacherHourlySalary.getText().trim().isEmpty()) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("Hourly salary can not be left blank, please fill it in.");
				alert.showAndWait();	
					
			} else if (comboBoxTeacherTitle.getSelectionModel().isEmpty()) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("Title can not be left blank, please choose a title.");
				alert.showAndWait();
				
			} else if (comboBoxTeacherDepartment.getSelectionModel().isEmpty()) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("Department can not be left blank, please choose a department.");
				alert.showAndWait();
				
			} else {
				 
				Teacher newTeacher = new Teacher(teacherName, teacherAddress, teacherTitle, hourlySalary, department);
				
				teacherRegister.getListOfTeachers().add(newTeacher);
				department.getEmployedTeachers().add(newTeacher);
				
				textFieldTeacherName.clear();
				textFieldTeacherAddress.clear();
				textFieldTeacherHourlySalary.clear();
				comboBoxTeacherTitle.setValue(null);
				comboBoxTeacherDepartment.setValue(null);

				listViewTeachersInTabCourse.refresh();
				listViewTeachersAtCourse.refresh();
				tableViewTeachers.refresh();
				listViewInformationAboutDepartment.refresh();
				textFieldEmployeeID.setText(newTeacher.getEmployeeID());

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(teacherName + " with ID number " + newTeacher.getEmployeeID() + " has been successfully created");
				alert.showAndWait();
			} 
			
		} //Funkar inte
			catch(NumberFormatException e) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("Numbers only");
				alert.showAndWait();
			}
				
			
		
	}

	// Update Teacher button
	@FXML
	private void buttonUpdateTeacher_Click(ActionEvent actionEvent) {
		String teacherName = textFieldTeacherName.getText();
		String teacherAddress = textFieldTeacherAddress.getText();
		String employeeID = textFieldEmployeeID.getText();
		String teacherTitle = comboBoxTeacherTitle.getSelectionModel().getSelectedItem();
		Department teacherDepartment = comboBoxTeacherDepartment.getSelectionModel().getSelectedItem();

		String teacherHourlySalaryAsString = textFieldTeacherHourlySalary.getText();
		double teacherHourlySalaryAsDouble = Double.parseDouble(teacherHourlySalaryAsString);

		teacherRegister.updateTeacher(teacherName, teacherAddress, teacherTitle, employeeID, teacherDepartment,
				teacherHourlySalaryAsDouble);

		tableViewTeachers.refresh();
		listViewTeachersInTabCourse.refresh();
		listViewTeachersAtCourse.refresh();

	}

	@FXML
	private void buttonRemoveTeacher_Click(ActionEvent actionEvent) {
		Teacher teacherToRemove = tableViewTeachers.getSelectionModel().getSelectedItem();
		teacherRegister.removeTeacher(teacherToRemove);
		

		tableViewTeachers.refresh();
		listViewTeachersInTabCourse.refresh();
		listViewTeachersAtCourse.refresh();
	}

	// --------------------------Tab Department(Buttons)--------------------------

	// Add department button
	@FXML
	private void buttonAddDepartment_Click(ActionEvent event) {
		String departmentName = textFieldDepartmentName.getText();
		String departmentAddress = textFieldDepartmentAddress.getText();
		String deparmentBudgetAsString = textFieldDepartmentBudget.getText();
		double departmentBudgetAsInt = Double.parseDouble(deparmentBudgetAsString);

		Department newDepartment = new Department(departmentName, departmentAddress, departmentBudgetAsInt);
		departmentRegister.getListOfDepartments().add(newDepartment);
		
		tableViewDepartments.refresh();

	}

	// Update Department button
	@FXML
	private void buttonUpdateDepartment_Click(ActionEvent actionEvent) {
		String departmentName = textFieldDepartmentName.getText();
		String departmentAddress = textFieldDepartmentAddress.getText();

		String departmentBudgetAsString = textFieldDepartmentBudget.getText();
		double departmentBudgetAsInt = Double.parseDouble(departmentBudgetAsString);

		Department departmentToUpdate = tableViewDepartments.getSelectionModel().getSelectedItem();

		departmentToUpdate.setName(departmentName);
		departmentToUpdate.setAddress(departmentAddress);
		departmentToUpdate.setBudget(departmentBudgetAsInt);

		tableViewDepartments.refresh();

		tableViewDepartments.refresh();

	}

	@FXML
	private void buttonRemoveDepartment_Click(ActionEvent actionEvent) {
		Department departmentToRemove = tableViewDepartments.getSelectionModel().getSelectedItem();
		departmentRegister.deleteDepartment(departmentToRemove);
		tableViewCourses.refresh();
	}

	// --------------------------Tab Manage teaching hours (Buttons)-------------------------
	
	@FXML
	private void buttonAddTeachingHours_Click(ActionEvent actionEvent) {
		Teacher tmpTeacher = listViewTeacherManageTeachingHours.getSelectionModel().getSelectedItem();
		if(tmpTeacher != null) {
		String hoursToBeAddedAsString = textFieldManageTeachingHours.getText();
			int hoursToBeAddedAsInt = Integer.parseInt(hoursToBeAddedAsString);
			
			tmpTeacher.addHours(comboBoxCourseManageTeachingHours.getSelectionModel().getSelectedItem(), hoursToBeAddedAsInt);
			
			textAreaManageTeachingHours.setText(tmpTeacher.getTeachingCourse().toString());
		}
	}
	
	@FXML
	private void buttonRemoveTeachingHours_Click(ActionEvent actionEvent) {
		Teacher tmpTeacher = listViewTeacherManageTeachingHours.getSelectionModel().getSelectedItem();
		if(tmpTeacher != null) {
		String hoursToBeremoveAsString = textFieldManageTeachingHours.getText();
			int hoursToBeremoveAsInt = Integer.parseInt(hoursToBeremoveAsString);
			
			tmpTeacher.removeHours(comboBoxCourseManageTeachingHours.getSelectionModel().getSelectedItem(), hoursToBeremoveAsInt);
			
			textAreaManageTeachingHours.setText(tmpTeacher.getTeachingCourse().toString());
		}	
		
	}
	


	// Vad gör dessa??
	// Ingen aning men de känns viktiga /Rosa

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

		// Set information in tab course invisible when no option is chosen.
		buttonAddCourse.setVisible(false);
		buttonUpdateCourse.setVisible(false);
		buttonRemoveCourse.setVisible(false);
		buttonAssignTeacherToCourse.setVisible(false);
		labelCourseName.setVisible(false);
		labelCourseCredits.setVisible(false);
		labelCourseLevel.setVisible(false);
		labelCourseResponsibleTeacher.setVisible(false);
		labelAssignTeacherToCourse.setVisible(false);
		labelTeachersAtCourse.setVisible(false);
		comboBoxCourseLevel.setVisible(false);
		comboBoxResponsibleTeacher.setVisible(false);
		textFieldCourseName.setVisible(false);
		textFieldCourseCredits.setVisible(false);
		listViewTeachersInTabCourse.setVisible(false);
		listViewTeachersAtCourse.setVisible(false);
		listViewTeachersAtCourse.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

		// Set information in tab teacher invisible when no option is chosen.
		comboBoxTeacherTitle.setVisible(false);
		comboBoxTeacherDepartment.setVisible(false);
		labelTeacherFullName.setVisible(false);

		labelTeacherAddress.setVisible(false);
		labelTeacherHourlySalary.setVisible(false);
		labelTeacherTitle.setVisible(false);
		labelTeacherDepartment.setVisible(false);
		labelTeacherIDCannotBeChanged.setVisible(false);
		buttonAddTeacher.setVisible(false);
		buttonUpdateTeacher.setVisible(false);
		buttonRemoveTeacher.setVisible(false);
		textFieldTeacherName.setVisible(false);
		textFieldTeacherAddress.setVisible(false);
		textFieldTeacherHourlySalary.setVisible(false);
		textFieldEmployeeID.setVisible(false);

		// Set information in tab department invisible when no option is chosen.
		
		
		// Set information in tab manage teaching hours invisible when no option is chosen.

		
		listViewTeacherManageTeachingHours.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

		// Courses table view
		columnCourseName.setCellValueFactory(new PropertyValueFactory<Course, String>("name"));
		columnCourseCode.setCellValueFactory(new PropertyValueFactory<Course, String>("courseCode"));
		columnCourseCredits.setCellValueFactory(new PropertyValueFactory<Course, Double>("courseCredits"));
		columnCourseLevel.setCellValueFactory(new PropertyValueFactory<Course, String>("level"));
		columnCourseResponsibleTeacher
				.setCellValueFactory(new PropertyValueFactory<Course, Teacher>("responsibleTeacher"));
		tableViewCourses.setItems(courseRegister.getListOfCourses());

		tableViewCourses.refresh();

		// Teacher table view
		columnTeacherName.setCellValueFactory(new PropertyValueFactory<Teacher, String>("name"));
		columnTeacherID.setCellValueFactory(new PropertyValueFactory<Teacher, String>("employeeID"));
		columnTeacherTitle.setCellValueFactory(new PropertyValueFactory<Teacher, String>("title"));
		columnTeacherAddress.setCellValueFactory(new PropertyValueFactory<Teacher, String>("address"));
		columnTeacherHourlySalary.setCellValueFactory(new PropertyValueFactory<Teacher, Double>("hourlySalary"));
		columnTeacherDepartment.setCellValueFactory(new PropertyValueFactory<Teacher, Department>("department"));
		tableViewTeachers.setItems(teacherRegister.getListOfTeachers());

		tableViewTeachers.refresh();

		// Department table view
		columnDepartmentName.setCellValueFactory(new PropertyValueFactory<Department, String>("name"));
		columnDepartmentAddress.setCellValueFactory(new PropertyValueFactory<Department, String>("address"));
		columnDepartmentBudget.setCellValueFactory(new PropertyValueFactory<Department, Double>("budget"));
		tableViewDepartments.setItems(departmentRegister.getListOfDepartments());

		tableViewDepartments.refresh();

		// -------------------------------Tab Course-------------------------------

		// Create list of levels in ComboBox in tab Course
		comboBoxCourseLevel.getItems().addAll("First Cycle", "Second Cycle", "Third Cycle");

		// Create list of options to execute in tab Course
		comboBoxOptionsManageCourse.getItems().addAll("Create new course", "Update existing course", "Remove course",
				"Display teachers at a course", "Assign teacher to course");

		// Create list of teachers in ComboBox in tab Course
		comboBoxResponsibleTeacher.setItems(teacherRegister.getListOfTeachers());

		// Create list of teachers in listView in tab Course
		listViewTeachersInTabCourse.setItems(teacherRegister.getListOfTeachers());

		// select option in combobox and make visable/invisable items
		comboBoxOptionsManageCourse.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldSelection, newSelection) -> {
					if (newSelection == "Create new course") {

						textAreaCourseOptionGuide.setText(
								"Excellent choice!\n\nPlease enter course information in \nboxes to the right. All boxes should\n be filled in.\n\nProceed by clicking create.");

						buttonAddCourse.setVisible(true);
						buttonUpdateCourse.setVisible(false);
						buttonRemoveCourse.setVisible(false);
						labelCourseName.setVisible(true);
						labelCourseCredits.setVisible(true);
						labelCourseLevel.setVisible(true);
						labelCourseResponsibleTeacher.setVisible(true);
						comboBoxCourseLevel.setVisible(true);
						comboBoxResponsibleTeacher.setVisible(true);
						textFieldCourseName.setVisible(true);
						textFieldCourseCredits.setVisible(true);

						buttonAssignTeacherToCourse.setVisible(false);
						labelAssignTeacherToCourse.setVisible(false);
						labelTeachersAtCourse.setVisible(false);
						listViewTeachersInTabCourse.setVisible(false);
						listViewTeachersAtCourse.setVisible(false);

						textFieldCourseName.clear();
						textFieldCourseCredits.clear();
						comboBoxCourseLevel.setValue(null);
						comboBoxResponsibleTeacher.setValue(null);

					} else if (newSelection == "Update existing course") {

						textAreaCourseOptionGuide.setText(
								"Okay, I can help you with that.\n\nUpdate information in the boxes to \nthe right. \n\nProceed by clicking update.");

						buttonAddCourse.setVisible(false);
						buttonUpdateCourse.setVisible(true);
						buttonRemoveCourse.setVisible(false);
						labelCourseName.setVisible(true);
						labelCourseCredits.setVisible(true);
						labelCourseLevel.setVisible(true);
						labelCourseResponsibleTeacher.setVisible(true);
						comboBoxCourseLevel.setVisible(true);
						comboBoxResponsibleTeacher.setVisible(true);
						textFieldCourseName.setVisible(true);
						textFieldCourseCredits.setVisible(true);

						buttonAssignTeacherToCourse.setVisible(false);
						labelAssignTeacherToCourse.setVisible(false);
						labelTeachersAtCourse.setVisible(false);
						listViewTeachersInTabCourse.setVisible(false);
						listViewTeachersAtCourse.setVisible(false);

					}

				else if (newSelection == "Remove course") {

						textAreaCourseOptionGuide.setText(
								"I am sorry to hear that you want to \ndelete a course.\n\nPlease select the course that you\nwould like to remove from table\nabove.\n\nProceed by clicking remove.");

						buttonAddCourse.setVisible(false);
						buttonUpdateCourse.setVisible(false);
						buttonRemoveCourse.setVisible(true);
						labelCourseName.setVisible(false);
						labelCourseCredits.setVisible(false);
						labelCourseLevel.setVisible(false);
						labelCourseResponsibleTeacher.setVisible(false);
						comboBoxCourseLevel.setVisible(false);
						comboBoxResponsibleTeacher.setVisible(false);
						textFieldCourseName.setVisible(false);
						textFieldCourseCredits.setVisible(false);

						buttonAssignTeacherToCourse.setVisible(false);
						labelAssignTeacherToCourse.setVisible(false);
						labelTeachersAtCourse.setVisible(false);
						listViewTeachersInTabCourse.setVisible(false);
						listViewTeachersAtCourse.setVisible(false);

					} else if (newSelection == "Display teachers at a course") {
						textAreaCourseOptionGuide.setText(
								"Of course!\n\nSelect a course in table above. \nTeachers at the chosen course will \nbe shown to the right.");

						listViewTeachersAtCourse.setVisible(true);
						labelTeachersAtCourse.setVisible(true);

						buttonAddCourse.setVisible(false);
						buttonUpdateCourse.setVisible(false);
						buttonRemoveCourse.setVisible(false);
						buttonAssignTeacherToCourse.setVisible(false);
						labelCourseName.setVisible(false);
						labelCourseCredits.setVisible(false);
						labelCourseLevel.setVisible(false);
						labelCourseResponsibleTeacher.setVisible(false);
						labelAssignTeacherToCourse.setVisible(false);
						comboBoxCourseLevel.setVisible(false);
						comboBoxResponsibleTeacher.setVisible(false);
						textFieldCourseName.setVisible(false);
						textFieldCourseCredits.setVisible(false);
						listViewTeachersInTabCourse.setVisible(false);
					}

				else if (newSelection == "Assign teacher to course") {
					textAreaCourseOptionGuide.setText("Please select a course from the table \nabove. \n\nProceed by clicking on a teacher to \nthe right and then proceed by \nclicking assign.");

						labelAssignTeacherToCourse.setVisible(true);
						labelTeachersAtCourse.setVisible(true);
						buttonAssignTeacherToCourse.setVisible(true);
						listViewTeachersInTabCourse.setVisible(true);
						listViewTeachersAtCourse.setVisible(true);

						buttonAddCourse.setVisible(false);
						buttonUpdateCourse.setVisible(false);
						buttonRemoveCourse.setVisible(false);
						labelCourseName.setVisible(false);
						labelCourseCredits.setVisible(false);
						labelCourseLevel.setVisible(false);
						labelCourseResponsibleTeacher.setVisible(false);
						comboBoxCourseLevel.setVisible(false);
						comboBoxResponsibleTeacher.setVisible(false);
						textFieldCourseName.setVisible(false);
						textFieldCourseCredits.setVisible(false);

					}

				});

		// Select Course in Table view and get information in text fields (and in
		// listView)
		tableViewCourses.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
			if (newSelection != null) {
				Course selectedCourse = tableViewCourses.getSelectionModel().getSelectedItem();
				textFieldCourseName.setText(selectedCourse.getName());
				double courseCreditsAsDouble = selectedCourse.getCourseCredits();
				String courseCreditsAsString = String.valueOf(courseCreditsAsDouble);
				textFieldCourseCredits.setText(courseCreditsAsString);
				comboBoxCourseLevel.setValue(newSelection.getLevel());
				comboBoxResponsibleTeacher.setValue(newSelection.getResponsibleTeacher());

				listViewTeachersAtCourse.setItems(selectedCourse.getTeachersAtCourse());

				tableViewCourses.refresh();

			}
		});

		// -----------------------------Tab Teacher-----------------------------

		// Create list of departments in ComboBox in tab teachers
		comboBoxTeacherDepartment.setItems(departmentRegister.getListOfDepartments());

		// Create list of Titles in ComboBox in tab teachers
		comboBoxTeacherTitle.getItems().addAll("Lecturer", "Assistant Professor", "Associate Professor", "Professor");

		// Create list of options to execute in tab Course
		comboBoxOptionsManageTeacher.getItems().addAll("Create new teacher", "Update existing teacher",
				"Remove teacher");

		// select option in combo box and make visible/invisible items
		comboBoxOptionsManageTeacher.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldSelection, newSelection) -> {
					if (newSelection == "Create new teacher") {

						textAreaTeacherOptionGuide.setText(
								"Excellent choice!\n\nPlease fill in all relevant information in the \nboxes to the right.\n\nProceed by clicking create.");


						comboBoxTeacherTitle.setVisible(true);
						comboBoxTeacherDepartment.setVisible(true);
						labelTeacherFullName.setVisible(true);
						labelTeacherAddress.setVisible(true);
						labelTeacherHourlySalary.setVisible(true);
						labelTeacherTitle.setVisible(true);
						labelTeacherDepartment.setVisible(true);
						labelTeacherIDCannotBeChanged.setVisible(false);
						buttonAddTeacher.setVisible(true);
						textFieldTeacherName.setVisible(true);
						textFieldTeacherAddress.setVisible(true);
						textFieldTeacherHourlySalary.setVisible(true);
						
						textFieldEmployeeID.setVisible(false);						
						buttonUpdateTeacher.setVisible(false);
						buttonRemoveTeacher.setVisible(false);
						textFieldEmployeeID.setVisible(false);

						textFieldTeacherName.clear();
						textFieldTeacherAddress.clear();
						textFieldTeacherHourlySalary.clear();
						textFieldEmployeeID.clear();
						comboBoxTeacherTitle.setValue(null);
						comboBoxTeacherDepartment.setValue(null);

					} else if (newSelection == "Update existing teacher") {
						textAreaTeacherOptionGuide.setText(
								"Okay, I can help you with that.\n\nPlease select a teacher in table and make\n your changes in boxes to the right.\n\nProceed by clicking update.");

						comboBoxTeacherTitle.setVisible(true);
						comboBoxTeacherDepartment.setVisible(true);
						labelTeacherFullName.setVisible(true);
						labelTeacherAddress.setVisible(true);
						labelTeacherHourlySalary.setVisible(true);
						labelTeacherTitle.setVisible(true);
						labelTeacherDepartment.setVisible(true);
						labelTeacherIDCannotBeChanged.setVisible(true);
						textFieldTeacherName.setVisible(true);
						textFieldTeacherAddress.setVisible(true);
						textFieldTeacherHourlySalary.setVisible(true);
						textFieldEmployeeID.setVisible(true);
						tableViewTeachers.setVisible(true);

						buttonUpdateTeacher.setVisible(true);

						buttonRemoveTeacher.setVisible(false);
						buttonAddTeacher.setVisible(false);

					} else if (newSelection == "Remove teacher") {

						textAreaTeacherOptionGuide.setText(
								"I am sorry to hear that you want to delete a \nteacher.\n\nPlease select the teacher that you would \nlike remove from the table.\n\nProceed by clicking Remove.");
						tableViewTeachers.setVisible(true);
						buttonRemoveTeacher.setVisible(true);
						textFieldEmployeeID.setVisible(false);
						comboBoxTeacherTitle.setVisible(false);
						comboBoxTeacherDepartment.setVisible(false);
						labelTeacherFullName.setVisible(false);
						labelTeacherAddress.setVisible(false);
						labelTeacherHourlySalary.setVisible(false);
						labelTeacherTitle.setVisible(false);
						labelTeacherDepartment.setVisible(false);
						labelTeacherIDCannotBeChanged.setVisible(false);
						textFieldTeacherName.setVisible(false);
						textFieldTeacherAddress.setVisible(false);
						textFieldTeacherHourlySalary.setVisible(false);
						buttonAddTeacher.setVisible(false);
						buttonUpdateTeacher.setVisible(false);

					}
				});

		// Select teacher in Table view and get information in text fields (and in
		// textArea)
		tableViewTeachers.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
			if (newSelection != null) {
				Teacher selectedTeacher = tableViewTeachers.getSelectionModel().getSelectedItem();

				textFieldTeacherName.setText(selectedTeacher.getName());
				textFieldTeacherAddress.setText(selectedTeacher.getAddress());
				textFieldEmployeeID.setText(selectedTeacher.getEmployeeID());

				double teacherSalaryAsDouble = selectedTeacher.getHourlySalary();
				String teacherSalaryAsString = String.valueOf(teacherSalaryAsDouble);

				textFieldTeacherHourlySalary.setText(teacherSalaryAsString);
				comboBoxTeacherTitle.setValue(selectedTeacher.getTitle());
				comboBoxTeacherDepartment.setValue(selectedTeacher.getDepartment());

				// comboBoxTeacherDepartment.setSelectionModel(selectedTeacher.getDepartment());

				/*
				 * // Adding hashmap to observable list in order to display in List view final
				 * ObservableList<Course> newObservableList =
				 * FXCollections.observableArrayList();
				 * newObservableList.addAll(selectedTeacher.getTeachingCourse().keySet());
				 * listViewTeachingCourses.setItems(newObservableList);
				 * 
				 * textAreaInformationAboutTeacher.appendText("Name: " +
				 * selectedTeacher.getName() + "\nID: " + selectedTeacher.getEmployeeID() +
				 * "\n\nWorks in:\t" + selectedTeacher.getDepartment() + "\nTeaches:\t" +
				 * String.valueOf(selectedTeacher.getTeachingCourse()) +
				 * "\n_______________________________\n");
				 */

				// setText(selectedTeacher.getName() + "\nWorks in: " +
				// selectedTeacher.getDepartment() + "\nTeaches:" + selectedTeacher);

				// comboBoxTeacherTitle.setItems(selectedTeacher.getTitle());
			}
		});

		// -----------------------------Tab Department-----------------------------
		
		
		comboBoxOptionsManageDepartment.getItems().addAll("Create new department", "Update existing department", "Delete department");	

		/*
		 * om vi löser hur vi kan gömma textFields och liknande kan vi ha med detta
		 * 
		 * comboBoxOptionsOfFunctions.getItems().addAll("Add course" +
		 * "Update course information" + "Delete course");
		 * 
		 * comboBoxOptionsOfFunctions.getSelectionModel().selectedItemProperty().
		 * addListener((obs, oldSelection, newSelection) -> { if(newSelection != null) {
		 * 
		 * }
		 * }); 
		 */

		// Select teacher in Table view and get information in text fields (and text
		// area)
		tableViewDepartments.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldSelection, newSelection) -> {
					if (newSelection != null) {
						Department selectedDepartment = tableViewDepartments.getSelectionModel().getSelectedItem();

						textFieldDepartmentName.setText(selectedDepartment.getName());
						textFieldDepartmentAddress.setText(selectedDepartment.getAddress());
						double departmentBudgetAsDouble = selectedDepartment.getBudget();
						String departmentBudgetAsString = String.valueOf(departmentBudgetAsDouble);
						textFieldDepartmentBudget.setText(departmentBudgetAsString);

						listViewInformationAboutDepartment.setItems(newSelection.getEmployedTeachers());
						
						// setText(newSelection.getName() + "\n\nTeachers:" +
						// newSelection.getEmployedTeachers().toString());

					}
				});
		
		// select option in combo box and make visible/invisible items
		comboBoxOptionsManageDepartment.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldSelection, newSelection) -> {
					if (newSelection == "Create new department") {

						textAreaTeacherOptionGuide.setText(
								"Excellent choice!\nPlease enter teacher information in boxes below. All boxes should be filled.\nProceed by clicking create.");

						comboBoxTeacherTitle.setVisible(true);
						comboBoxTeacherDepartment.setVisible(true);
						labelTeacherFullName.setVisible(true);
						labelTeacherAddress.setVisible(true);
						labelTeacherHourlySalary.setVisible(true);
						labelTeacherTitle.setVisible(true);
						labelTeacherDepartment.setVisible(true);
						buttonAddTeacher.setVisible(true);
						textFieldTeacherName.setVisible(true);
						textFieldTeacherAddress.setVisible(true);
						textFieldTeacherHourlySalary.setVisible(true);
						
						textFieldEmployeeID.setVisible(false);						
						buttonUpdateTeacher.setVisible(false);
						buttonRemoveTeacher.setVisible(false);
						textFieldEmployeeID.setVisible(false);

						textFieldTeacherName.clear();
						textFieldTeacherAddress.clear();
						textFieldTeacherHourlySalary.clear();
						textFieldEmployeeID.clear();

					} else if (newSelection == "Update existing department") {
						textAreaTeacherOptionGuide.setText(
								"Okay, I can help you with that.\nChoose a teacher in table and make your changes in boxes below, I will help you by filling the boxes with previouse information.\nProceed by clicking Update.");

						comboBoxTeacherTitle.setVisible(true);
						comboBoxTeacherDepartment.setVisible(true);
						labelTeacherFullName.setVisible(true);
						labelTeacherAddress.setVisible(true);
						labelTeacherHourlySalary.setVisible(true);
						labelTeacherTitle.setVisible(true);
						labelTeacherDepartment.setVisible(true);
						labelTeacherIDCannotBeChanged.setVisible(true);
						textFieldTeacherName.setVisible(true);
						textFieldTeacherAddress.setVisible(true);
						textFieldTeacherHourlySalary.setVisible(true);
						textFieldEmployeeID.setVisible(true);
						tableViewTeachers.setVisible(true);

						buttonUpdateTeacher.setVisible(true);

						buttonRemoveTeacher.setVisible(false);
						buttonAddTeacher.setVisible(false);

					} else if (newSelection == "Delete department") {

						textAreaTeacherOptionGuide.setText(
								"I am sorry to hear that you want to delete a teacher.\nPlease select the teacher that you would like to delete from table below.\nProceed by clicking Remove.");
						tableViewTeachers.setVisible(true);
						buttonRemoveTeacher.setVisible(true);
						textFieldEmployeeID.setVisible(true);

						comboBoxTeacherTitle.setVisible(false);
						comboBoxTeacherDepartment.setVisible(false);
						labelTeacherFullName.setVisible(false);
						labelTeacherAddress.setVisible(false);
						labelTeacherHourlySalary.setVisible(false);
						labelTeacherTitle.setVisible(false);
						labelTeacherDepartment.setVisible(false);
						textFieldTeacherName.setVisible(false);
						textFieldTeacherAddress.setVisible(false);
						textFieldTeacherHourlySalary.setVisible(false);
						buttonAddTeacher.setVisible(false);
						buttonUpdateTeacher.setVisible(false);

					}
				});

		

		// --------------------- Tab Manage teaching hours-------------------

		// List of teachers in ComboBox in tab manage teaching hours
//		comboBoxTeacherManageTeachingHours.setItems(teacherRegister.getListOfTeachers());
		comboBoxCourseManageTeachingHours.setItems(courseRegister.getListOfCourses());
	/*	

		if (comboBoxTeacherManageTeachingHours.getSelectionModel().selectedItemProperty() == null) {
			textAreaManageTeachingHours.setText("You have selected a teacher, please select a course too.");
		}
		if (comboBoxCourseManageTeachingHours.getSelectionModel().selectedItemProperty() == null) {
			textAreaManageTeachingHours.setText("You have selected a course, please select a course too.");
		} else {
			comboBoxTeacherManageTeachingHours.getSelectionModel().selectedItemProperty()
					.addListener((obs, oldTeacher, newTeacher) -> {
						if (newTeacher != null) {
						
//							comboBoxTeacherManageTeachingHours.setItems(newTeacher.getTeachingCourse());
							
							textAreaManageTeachingHours.setText("You have selected teacher " + newTeacher.getName());
							comboBoxCourseManageTeachingHours.getSelectionModel().selectedItemProperty()
									.addListener((options, oldCourse, newCourse) -> {
										if (newCourse != null) {
											textAreaManageTeachingHours
													.setText("You have selected course " + newCourse.getName());
											
																					}
									});
			
						}
					});
		}
		
		if(comboBoxCourseManageTeachingHours.getSelectionModel().getSelectedItem() != null) {
			Course selectedCourse = comboBoxCourseManageTeachingHours.getSelectionModel().getSelectedItem();
			listViewTeacherManageTeachingHours.setItems(selectedCourse.getTeachersAtCourse());
	
		}
		*/
		//istället för att välja lärare för kanske man kan välja kurs först. Då är det lättare att få upp lista över lärare som tillhör en specifik kurs.
	comboBoxCourseManageTeachingHours.setItems(courseRegister.getListOfCourses());
	
	comboBoxCourseManageTeachingHours.getSelectionModel().selectedItemProperty()
	.addListener((obsCourse, oldCourse, newCourse) -> {
		if (newCourse != null) {
				Course tmpCourse = comboBoxCourseManageTeachingHours.getSelectionModel().getSelectedItem();
				listViewTeacherManageTeachingHours.setItems(tmpCourse.getTeachersAtCourse());
				
			
				listViewTeacherManageTeachingHours.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldTeacher, newTeacher) -> {
					if (newTeacher != null) {

						textAreaManageTeachingHours.setText(newTeacher.getTeachingCourse().toString());
						
					}
				});

				
			/*	
				listViewTeacherManageTeachingHours.getSelectionModel().selectedItemProperty()
				.addListener((obsTeacher, oldTeacher, newTeacher) -> {
					if (newTeacher != null) {				
					
					}
					});
				*/
		}

	});
	
	}
}
