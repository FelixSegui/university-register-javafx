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
	private ComboBox<Teacher> comboBoxTeacherTeachingCourse;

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
	private TextArea textAreaInformationAboutTeacher;

	@FXML
	private ComboBox<String> comboBoxTeacherTitle;

	@FXML
	private ComboBox<Department> comboBoxTeacherDepartment;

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

	@FXML
	private TextArea textAreaInfomrationAboutDepartment;

	// ----------------------------Tab Course(buttons)----------------------------

	// Add course button

	@FXML
	private void buttonAddCourse_Click(ActionEvent actionEvent) {
		String courseName = textFieldCourseName.getText();
		String courseCode = textFieldCourseCode.getText();
		String courseLevel = comboBoxCourseLevel.getSelectionModel().getSelectedItem();
		String courseCreditsAsString = textFieldCourseCredits.getText();
//Lägg till try här för att sen kunna catch att man inte kan skriva i bokstäver
		double courseCreditsAsDouble = Double.parseDouble(courseCreditsAsString);
		Teacher responsibleTeacher = comboBoxResponsibleTeacher.getSelectionModel().getSelectedItem();

		Course newCourse = new Course(courseCode, courseName, courseCreditsAsDouble, courseLevel, responsibleTeacher);
		responsibleTeacher.addTeachingCourse(newCourse);
		newCourse.setResponsibleTeacher(responsibleTeacher);

		courseRegister.getListOfCourses().add(newCourse);

		tableViewCourses.refresh();
	}

	// Update course button
	@FXML
	private void buttonUpdateCourse_Click(ActionEvent actionEvent) {
		String courseCode = textFieldCourseCode.getText();
		String courseName = textFieldCourseName.getText();
		String courseCreditsAsString = textFieldCourseCredits.getText();
		double courseCreditsAsDouble = Double.parseDouble(courseCreditsAsString);
		String courseLevel = comboBoxCourseLevel.getSelectionModel().getSelectedItem();
		Teacher responsibleTeacher = comboBoxResponsibleTeacher.getSelectionModel().getSelectedItem();

		courseRegister.updateCourse(courseCode, courseName, courseCreditsAsDouble, courseLevel, responsibleTeacher);
		comboBoxTeacherTitle.getSelectionModel().getSelectedItem();
	}

	@FXML
	private void buttonRemoveCourse_Click(ActionEvent actionEvent) {
		Course courseToRemove = tableViewCourses.getSelectionModel().getSelectedItem();
		courseRegister.deleteCourse(courseToRemove);

		tableViewCourses.refresh();

	}

	// --------------------------Tab Teacher(Buttons)-------------------------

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

	@FXML
	private void buttonRemoveTeacher_Click(ActionEvent actionEvent) {
		Teacher teacherToRemove = tableViewTeachers.getSelectionModel().getSelectedItem();
		teacherRegister.removeTeacher(teacherToRemove);
		tableViewTeachers.refresh();
	}

	// --------------------------Tab Department(Buttons)--------------------------

	// Add department button
	@FXML
	private void buttonAddDepartment_Click(ActionEvent event) {
		String departmentName = textFieldDepartmentName.getText();
		String departmentAddress = textFieldDepartmentAddress.getText();
		String deparmentBudgetAsString = textFieldDepartmentBudget.getText();
		int departmentBudgetAsInt = Integer.parseInt(deparmentBudgetAsString);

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
		int departmentBudgetAsInt = Integer.parseInt(departmentBudgetAsString);

		departmentRegister.updateDepartment(departmentName, departmentAddress, departmentBudgetAsInt);

	}

	@FXML
	private void buttonRemoveDepartment_Click(ActionEvent actionEvent) {
		Department departmentToRemove = tableViewDepartments.getSelectionModel().getSelectedItem();
		departmentRegister.deleteDepartment(departmentToRemove);
		tableViewCourses.refresh();
	}

	// Vad gör dessa??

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
		columnCourseCredits.setCellValueFactory(new PropertyValueFactory<Course, Double>("courseCredits"));
		columnCourseLevel.setCellValueFactory(new PropertyValueFactory<Course, String>("level"));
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
		columnDepartmentBudget.setCellValueFactory(new PropertyValueFactory<Department, Integer>("budget"));
		tableViewDepartments.setItems(departmentRegister.getListOfDepartments());

		tableViewDepartments.refresh();

		// -------------------------------Tab Course-------------------------------

		// Create list of levels in ComboBox in tab Course
		comboBoxCourseLevel.getItems().addAll("First Cycle", "Second Cycle", "Third Cycle");

		// Create list of teachers in ComboBox in tab Course
		comboBoxResponsibleTeacher.setItems(teacherRegister.getListOfTeachers());

		// Select Course in Table view and get information in text fields (and in
		// textArea)
		tableViewCourses.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
			if (newSelection != null) {
				Course selectedCourse = tableViewCourses.getSelectionModel().getSelectedItem();
				textFieldCourseName.setText(selectedCourse.getName());
				textFieldCourseCode.setText(selectedCourse.getCourseCode());
				double courseCreditsAsDouble = selectedCourse.getCourseCredits();
				String courseCreditsAsString = String.valueOf(courseCreditsAsDouble);
				textFieldCourseCredits.setText(courseCreditsAsString);

				textAreaInformationAboutCourse.setText("responsible teacher for " + selectedCourse.getName() + " is: \n"
						+ selectedCourse.getResponsibleTeacher() + "\n\n Teachers teaching this course:\n"
						+ selectedCourse.getTeachersAtCourse());

				tableViewCourses.refresh();

			}
		});

		// -----------------------------Tab Teacher-----------------------------

		// Create list of departments in ComboBox in tab teachers
		comboBoxTeacherDepartment.setItems(departmentRegister.getListOfDepartments());

		// Create list of Titles in ComboBox
		comboBoxTeacherTitle.getItems().addAll("Lecturer", "Assistant Professor", "Associate Professor", "Professor");

		// Select teacher in Table view and get information in text fields (and in
		// textArea)
		tableViewTeachers.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
			if (newSelection != null) {
				Teacher selectedTeacher = tableViewTeachers.getSelectionModel().getSelectedItem();
				textFieldTeacherEmployeeID.setText(selectedTeacher.getEmployeeID());
				textFieldTeacherName.setText(selectedTeacher.getName());
				textFieldTeacherAddress.setText(selectedTeacher.getAddress());
				double teacherSalaryAsDouble = selectedTeacher.getHourlySalary();
				String teacherSalaryAsString = String.valueOf(teacherSalaryAsDouble);
				textFieldTeacherHourlySalary.setText(teacherSalaryAsString);

				textAreaInformationAboutTeacher
						.setText(newSelection.getName() + "\n works in: " + newSelection.getDepartment()
								+ "\n responsible for:" + newSelection.getResponsibleTeacher() + "\nTeaches:");

				// comboBoxTeacherTitle.setItems(selectedTeacher.getTitle());

			}
		});

		// -----------------------------Tab Department-----------------------------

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

						tableViewDepartments.refresh();

					}
				});

		tableViewDepartments.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldSelection, newSelection) -> {
					if (newSelection != null) {
						Department selectedDepartment = tableViewDepartments.getSelectionModel().getSelectedItem();

						textAreaInfomrationAboutDepartment.setText("Teachers at" + selectedDepartment.getName() + ":\n"
								+ selectedDepartment.getEmployedTeachers().toString());

					}
				});
	}

}
