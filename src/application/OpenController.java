package application;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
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
	private TableColumn<Course, Teacher> columnCourseResponsibleTeacher;

	@FXML
	private TableColumn<Course, Department> columnCourseDepartment;

	@FXML
	private TextField textFieldCourseName;

	@FXML
	private TextField textFieldCourseCredits;

	@FXML
	private TextField textFieldTotalCostsForCourse;

	@FXML
	private ListView<Teacher> listViewTeachersAtCourse;

	@FXML
	private ComboBox<String> comboBoxCourseLevel;

	@FXML
	private ComboBox<Teacher> comboBoxResponsibleTeacher;

	@FXML
	private ComboBox<String> comboBoxOptionsManageCourse;

	@FXML
	private ComboBox<Department> comboBoxCourseBelongsToDepartment;

	// Namn

	@FXML
	private Button buttonAddCourse;

	@FXML
	private Button buttonUpdateCourse;

	@FXML
	private Button buttonRemoveCourse;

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
	private Label labelCourseResponse;

	@FXML
	private Label labelCourseCostsResponse;

	@FXML
	private Label labelCourseCode;

	@FXML
	private Label labelCourseCodeResponse;

	@FXML
	private Label labelTotalCostsForCourse;

	@FXML
	private Label labelDepartmentAtCourse;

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
	private TableColumn<Teacher, Integer> columnTeacherHourlySalary;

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
	private Label labelTeacherResponse;

	@FXML
	private Button buttonAddTeacher;

	@FXML
	private Button buttonUpdateTeacher;

	@FXML
	private Button buttonRemoveTeacher;

	// ----------------"Manage Departments tab" in Scene Builder-----------------

	@FXML
	private Label labelDepartmentResponse;

	@FXML
	private Label labelDepartmentName;

	@FXML
	private Label labelDepartmentAddress;

	@FXML
	private Label labelDepartmentBudget;

	@FXML
	private Label labelDepartmentDepartments;

	@FXML
	private Label labelDepartmentListOfTeachersAtDepartment;

	@FXML
	private Label labelDepartmentListOfCoursesAtDepartment;

	@FXML
	private Button buttonCreateDepartment;

	@FXML
	private Button buttonUpdateDepartment;

	@FXML
	private Button buttonDeleteDepartment;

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

	@FXML
	private ListView<Course> listViewCoursesAtDepartment;

	@FXML
	private TextArea textAreaEconomicalInformationAboutDepartment;

	// ----------------"Manage teachers at course" in Scene
	// Builder-------------------

	@FXML
	private ComboBox<String> comboBoxOptionsManageTeachersAtCourse;

	@FXML
	private ComboBox<Course> comboBoxManageTeachersAtCourseListOfCourses;

	@FXML
	private TextArea textAreaManageTeachersAtCourseInformationAboutTeacher;

	@FXML
	private TextField textFieldHoursToAddOrRemove;

	@FXML
	private ListView<Teacher> listViewManageTeachersAtCourseTeachersAtCourse;

	@FXML
	private ListView<Teacher> listViewManageTeachersAtCourseAllTeachers;

	@FXML
	private Label labelCourseInformation;

	@FXML
	private Label labelTeacherInformation;

	@FXML
	private Label labelEditTeachingHours;

	@FXML
	private Label labelAllTeachersInTabTeachersAtCourse;

	@FXML
	private Label labelCourseCodeInManageTeachersAtCourse;

	@FXML
	private Button buttonAddTeachingHours;

	@FXML
	private Button buttonRemoveTeachingHours;

//	@FXML
//	private Button buttonAssignTeacherToCourse_Click;

	@FXML
	private Button buttonAssignTeacherToCourse;

	@FXML
	private Button buttonRemoveTeacherFromCourse;

	// ----------------------------Tab Course(buttons)----------------------------

	// Add course button
	@FXML
	private void buttonAddCourse_Click(ActionEvent actionEvent) {

		try {
			String courseName = textFieldCourseName.getText();
			String courseCode = labelCourseCodeResponse.getText();
			String courseLevel = comboBoxCourseLevel.getSelectionModel().getSelectedItem();
			String courseCreditsAsString = textFieldCourseCredits.getText();
			int courseCreditsAsInt = Integer.parseInt(courseCreditsAsString);
			Teacher responsibleTeacher = comboBoxResponsibleTeacher.getSelectionModel().getSelectedItem();
			Department department = comboBoxCourseBelongsToDepartment.getSelectionModel().getSelectedItem();

			if (courseCreditsAsInt < 0) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText("Course credits can not be a negative value!");
				alert.showAndWait();

			} else if (responsibleTeacher.getResponsibleTeacher().size() > 2) {

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(responsibleTeacher.getName() + " is already responsible for "
						+ responsibleTeacher.getResponsibleTeacher()
						+ ". A teacher may only be responsible for a maximum of three courses.");
				alert.showAndWait();
				return;

			} else if (responsibleTeacher.getTotalCredits(responsibleTeacher) + courseCreditsAsInt > 30) {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(
						responsibleTeacher.getName() + " can not be responsible for more than 30 credits!");
				alert.showAndWait();
				return;

			} else if (courseLevel == "Third Cycle" && responsibleTeacher.getTitle() == "Lecturer") {

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(responsibleTeacher.getName() + " is a " + responsibleTeacher.getTitle()
						+ ". Third cycle courses can only have a Professor or Associate Professor as responsible teacher.");
				alert.showAndWait();

			} else if (courseLevel == "Third Cycle" && responsibleTeacher.getTitle() == "Assistant Professor") {

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(responsibleTeacher.getName() + " is a " + responsibleTeacher.getTitle()
						+ ". Third cycle courses can only have a Professor or Associate Professor as responsible teacher.");
				alert.showAndWait();

			} else {

				Course newCourse = new Course(courseName, courseCreditsAsInt, courseLevel, responsibleTeacher,
						department);
				responsibleTeacher.getResponsibleTeacher().add(newCourse);
				newCourse.setResponsibleTeacher(responsibleTeacher);

				courseRegister.getListOfCourses().add(newCourse);
				responsibleTeacher.addTeachingCourse(newCourse);
				newCourse.getTeachersAtCourse().add(responsibleTeacher);

				Alert newAlert = new Alert(Alert.AlertType.INFORMATION);
				newAlert.setContentText(courseName + " has been added with course code " + newCourse.getCourseCode());
				newAlert.showAndWait();

				textFieldCourseName.clear();
				textFieldCourseCredits.clear();
				comboBoxCourseLevel.setValue(null);
				comboBoxResponsibleTeacher.setValue(null);
				comboBoxCourseBelongsToDepartment.setValue(null);
				labelCourseCodeResponse.setText(newCourse.getCourseCode());

				listViewManageTeachersAtCourseAllTeachers.refresh();
				listViewTeachersAtCourse.refresh();
				tableViewTeachers.refresh();
				listViewInformationAboutDepartment.refresh();

				tableViewCourses.refresh();
			}

		} catch (NumberFormatException e) {
			Alert alert = new Alert(AlertType.ERROR);
			alert.setContentText("Please enter numbers correctly!");
			alert.showAndWait();

		}
	}

	// Update course button
	@FXML
	private void buttonUpdateCourse_Click(ActionEvent actionEvent) {
		try {
			Course courseToBeUpdated = tableViewCourses.getSelectionModel().getSelectedItem();
			String courseName = textFieldCourseName.getText();
			String courseCreditsAsString = textFieldCourseCredits.getText();
			double courseCreditsAsInt = Integer.parseInt(courseCreditsAsString);
			String courseLevel = comboBoxCourseLevel.getSelectionModel().getSelectedItem();
			Teacher previousResponsibleTeacher = courseToBeUpdated.getResponsibleTeacher();
			Teacher responsibleTeacher = comboBoxResponsibleTeacher.getSelectionModel().getSelectedItem();
			String courseCode = labelCourseCodeResponse.getText();
			Department department = comboBoxCourseBelongsToDepartment.getValue();

			if (courseLevel == "Third Cycle") {

				if (responsibleTeacher.getTitle() == "Lecturer") {

					Alert alert = new Alert(Alert.AlertType.INFORMATION);
					alert.setContentText(responsibleTeacher.getName() + " is a " + responsibleTeacher.getTitle()
							+ ". Third cycle courses can only have a Professor or Associate Professor as responsible teacher.");
					alert.showAndWait();

				} else if (responsibleTeacher.getTitle() == "Assistant Professor") {

					Alert alert = new Alert(Alert.AlertType.INFORMATION);
					alert.setContentText(responsibleTeacher.getName() + " is a " + responsibleTeacher.getTitle()
							+ ". Third cycle courses can only have a Professor or Associate Professor as responsible teacher.");
					alert.showAndWait();

				}

			} else if (responsibleTeacher.getResponsibleTeacher().size() > 2) {

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(responsibleTeacher.getName() + " is already responsible for "
						+ responsibleTeacher.getResponsibleTeacher()
						+ ". A teacher may only be responsible for a maximum of three courses.");
				alert.showAndWait();
				return;

<<<<<<< Updated upstream
			} else if (responsibleTeacher.getTotalCredits(responsibleTeacher) + courseCreditsAsInt > 30) {
				Alert alert = new Alert(Alert.AlertType.WARNING);
				alert.setContentText(
						responsibleTeacher.getName() + " can not be responsible for more than 30 credits!");
				alert.showAndWait();

=======
			} else if(responsibleTeacher.getTotalCredits(responsibleTeacher) + courseCreditsAsDouble > 30) { 
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(responsibleTeacher.getName() + " is already responsible for " + responsibleTeacher.getTotalCredits(responsibleTeacher) +". A teacher may only be responsible for a maximum of three courses.");
				alert.showAndWait();
			 
>>>>>>> Stashed changes
			} else {

				courseRegister.updateCourse(courseCode, courseName, courseCreditsAsInt, courseLevel, responsibleTeacher,
						department);
				responsibleTeacher.getResponsibleTeacher().add(courseToBeUpdated);
				previousResponsibleTeacher.getResponsibleTeacher().remove(courseToBeUpdated);

				tableViewCourses.refresh();
				textAreaEconomicalInformationAboutDepartment.clear();

			}
		}

		catch (NullPointerException e) {
			Alert alert = new Alert(Alert.AlertType.ERROR);
			alert.setContentText(
					"Please first select a teacher to update from table, or choose another option for managing courses.");
			alert.showAndWait();
		} catch (NumberFormatException e) {
			Alert alert = new Alert(Alert.AlertType.ERROR);
			alert.setContentText("Please enter course credit as a numbers!");
			alert.showAndWait();
		}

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
		try {
			String teacherName = textFieldTeacherName.getText();
			String teacherAddress = textFieldTeacherAddress.getText();
			String teacherTitle = comboBoxTeacherTitle.getSelectionModel().getSelectedItem();
			String hourlySalaryAsString = textFieldTeacherHourlySalary.getText();
			int hourlySalary = Integer.parseInt(hourlySalaryAsString);
			Department department = comboBoxTeacherDepartment.getSelectionModel().getSelectedItem();

			if (teacherName.contains(" ")) {
				String[] splitNames = teacherName.split(" ", 2);
				if (splitNames[0].length() < 2) {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("First name is too short!");
					alert.showAndWait();
				} else if (splitNames[1].length() < 2) {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("Last name is too short!");
					alert.showAndWait();
				} else {
					if (hourlySalary < 0) {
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

						Teacher newTeacher = new Teacher(teacherName, teacherAddress, teacherTitle, hourlySalary,
								department);

						teacherRegister.getListOfTeachers().add(newTeacher);
						department.getEmployedTeachers().add(newTeacher);

						textFieldTeacherName.clear();
						textFieldTeacherAddress.clear();
						textFieldTeacherHourlySalary.clear();
						comboBoxTeacherTitle.setValue(null);
						comboBoxTeacherDepartment.setValue(null);

						listViewManageTeachersAtCourseAllTeachers.refresh();
						listViewTeachersAtCourse.refresh();
						tableViewTeachers.refresh();
						listViewInformationAboutDepartment.refresh();

						Alert alert = new Alert(Alert.AlertType.INFORMATION);
						alert.setContentText(teacherName + " with ID number " + newTeacher.getEmployeeID()
								+ " has been successfully created");
						alert.showAndWait();
					}
				}
			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setContentText("Please write first and last name correctly.");
				alert.showAndWait();
			}

		} catch (NumberFormatException e) {

			Alert alert = new Alert(Alert.AlertType.ERROR);
			alert.setContentText("Please enter salary in numbers!");
			alert.showAndWait();
		}
	}

	// Update Teacher button

	@FXML
	private void buttonUpdateTeacher_Click(ActionEvent actionEvent) {
		try {
			String teacherName = textFieldTeacherName.getText();
			String teacherAddress = textFieldTeacherAddress.getText();
			String employeeID = textFieldEmployeeID.getText();
			String teacherTitle = comboBoxTeacherTitle.getSelectionModel().getSelectedItem();
			Department teacherDepartment = comboBoxTeacherDepartment.getSelectionModel().getSelectedItem();
			String teacherHourlySalaryAsString = textFieldTeacherHourlySalary.getText();
			int teacherHourlySalaryAsInt = Integer.parseInt(teacherHourlySalaryAsString);

			if (teacherName.contains(" ")) {
				String[] splitNames = teacherName.split(" ", 2);
				if (splitNames[0].length() < 2) {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("First name is too short!");
					alert.showAndWait();
				} else if (splitNames[1].length() < 2) {
					Alert alert = new Alert(AlertType.ERROR);
					alert.setContentText("Last name is too short!");
					alert.showAndWait();
				} else {
					if (teacherHourlySalaryAsInt < 0) {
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

						teacherRegister.updateTeacher(teacherName, teacherAddress, teacherTitle, employeeID,
								teacherDepartment, teacherHourlySalaryAsInt);
						tableViewTeachers.refresh();
						listViewManageTeachersAtCourseAllTeachers.refresh();
						listViewTeachersAtCourse.refresh();
						listViewInformationAboutDepartment.refresh();

						Alert alert = new Alert(Alert.AlertType.INFORMATION);
						alert.setContentText(teacherName + " has been updated.");
						alert.showAndWait();
					}
				}
			} else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setContentText("Please write first and last name correctly.");
				alert.showAndWait();
			}
		} catch (NumberFormatException e) {

			Alert alert = new Alert(Alert.AlertType.ERROR);
			alert.setContentText("Please enter salary in numbers!");
			alert.showAndWait();
		}
	}

	@FXML
	private void buttonRemoveTeacher_Click(ActionEvent actionEvent) {
		Teacher teacherToRemove = tableViewTeachers.getSelectionModel().getSelectedItem();
		teacherRegister.removeTeacher(teacherToRemove);

		tableViewTeachers.refresh();
		listViewManageTeachersAtCourseAllTeachers.refresh();
		listViewTeachersAtCourse.refresh();
		listViewInformationAboutDepartment.refresh();

	}

	// --------------------------Tab Department(Buttons)--------------------------

	// Add department button
	@FXML
	private void buttonAddDepartment_Click(ActionEvent event) {
		String departmentName = textFieldDepartmentName.getText();
		String departmentAddress = textFieldDepartmentAddress.getText();
		String deparmentBudgetAsString = textFieldDepartmentBudget.getText();
		double departmentBudgetAsInt = Double.parseDouble(deparmentBudgetAsString);

		// Nåt är lite lurt med denna den funkar bara typ 1 gång
		for (int i = 0; i < departmentRegister.getListOfDepartments().size(); i++) {
			if (departmentRegister.getListOfDepartments().get(i).getName().equals(departmentName)) {
				Alert alert = new Alert(AlertType.INFORMATION);
				alert.setContentText("That name already exists, please choose another name.");
				alert.showAndWait();
				return;
			}
		}
		if (departmentBudgetAsInt < 0) {
			Alert alert = new Alert(AlertType.INFORMATION);
			alert.setContentText("Budget can not be a negative value!");
			alert.showAndWait();
			// Lägg till varningar om det är tomt i textfields
		} else {
			Department newDepartment = new Department(departmentName, departmentAddress, departmentBudgetAsInt);
			departmentRegister.getListOfDepartments().add(newDepartment);

			tableViewDepartments.refresh();
		}
		return;
	}

	// Update Department button
	@FXML
	private void buttonUpdateDepartment_Click(ActionEvent actionEvent) {
		String departmentName = textFieldDepartmentName.getText();
		String departmentAddress = textFieldDepartmentAddress.getText();
		String departmentBudgetAsString = textFieldDepartmentBudget.getText();
		double departmentBudgetAsInt = Double.parseDouble(departmentBudgetAsString);

		for (int i = 0; i < departmentRegister.getListOfDepartments().size(); i++) {
			if (departmentRegister.getListOfDepartments().get(i).getName().equals(departmentName)) {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setContentText("That name already exists, please choose another name.");
				alert.showAndWait();
				return;
			}
		}

		if (departmentBudgetAsInt < 0) {
			Alert alert = new Alert(AlertType.ERROR);
			alert.setContentText("Budget can not be a negative value!");
			alert.showAndWait();

			//
		} else {
			Department departmentToUpdate = tableViewDepartments.getSelectionModel().getSelectedItem();

			departmentToUpdate.setName(departmentName);
			departmentToUpdate.setAddress(departmentAddress);
			departmentToUpdate.setBudget(departmentBudgetAsInt);

			tableViewDepartments.refresh();
		}

	}

	@FXML
	private void buttonCostsAtDepartment_Click(ActionEvent actionEvent) {

	}

	@FXML
	private void buttonRemoveDepartment_Click(ActionEvent actionEvent) {
		Department departmentToRemove = tableViewDepartments.getSelectionModel().getSelectedItem();
		departmentRegister.deleteDepartment(departmentToRemove);
		tableViewCourses.refresh();
	}

	// ---------------Tab Manage teachers at course (Buttons)-------------------

	@FXML
	private void buttonAddTeachingHours_Click(ActionEvent actionEvent) {
		Course tmpCourse = comboBoxManageTeachersAtCourseListOfCourses.getSelectionModel().getSelectedItem();
		Teacher tmpTeacher = listViewManageTeachersAtCourseTeachersAtCourse.getSelectionModel().getSelectedItem();

		if (tmpTeacher != null) {
			String hoursToBeAddedAsString = textFieldHoursToAddOrRemove.getText();
			int hoursToBeAddedAsInt = Integer.parseInt(hoursToBeAddedAsString);

			if (tmpTeacher.getTeachingCourse().get(tmpCourse) + hoursToBeAddedAsInt > 3600) {
				Alert alert = new Alert(AlertType.WARNING);
				alert.setContentText("It is not allowed to work more than 3600 hours!");
				alert.showAndWait();
			} else if (hoursToBeAddedAsInt < 0) {
				Alert alert = new Alert(AlertType.WARNING);
				alert.setContentText("Added hours can not be negative.");
				alert.showAndWait();
			} else {

				tmpTeacher.addHours(comboBoxManageTeachersAtCourseListOfCourses.getSelectionModel().getSelectedItem(),
						hoursToBeAddedAsInt);

				int hoursTaught = tmpTeacher.getTeachingCourse().get(tmpCourse);
				String hoursTaughtAsString = String.valueOf(hoursTaught);
				int totalSalary = hoursTaught * tmpTeacher.getHourlySalary();
				String totalSalaryAsString = String.valueOf(totalSalary);

				if (tmpTeacher.getTeachingCourse().get(tmpCourse) != 0) {

					textFieldHoursToAddOrRemove.clear();

					textAreaManageTeachersAtCourseInformationAboutTeacher.setText("Teacher:\t\t" + tmpTeacher.getName()
							+ "\nCourse:\t\t\t" + tmpCourse + "\nHours taught:\t" + hoursTaughtAsString
							+ "\nHourly salary:\t" + tmpTeacher.getHourlySalary() + "\nTotal salary:\t"
							+ totalSalaryAsString + "\n\n" + hoursToBeAddedAsInt + " hours were added.");

				} else {

					textAreaManageTeachersAtCourseInformationAboutTeacher.setText("Teacher:\t\t" + tmpTeacher.getName()
							+ "\nCourse:\t\t\t" + tmpCourse + "\nHours taught:\t" + "Zero");

				}

			}

		}
		textFieldHoursToAddOrRemove.clear();
		listViewInformationAboutDepartment.refresh();

	}

	@FXML
	private void buttonRemoveTeachingHours_Click(ActionEvent actionEvent) {

		Course tmpCourse = comboBoxManageTeachersAtCourseListOfCourses.getSelectionModel().getSelectedItem();
		Teacher tmpTeacher = listViewManageTeachersAtCourseTeachersAtCourse.getSelectionModel().getSelectedItem();

		if (tmpTeacher != null) {
			String hoursToBeRemovedAsString = textFieldHoursToAddOrRemove.getText();
			int hoursToBeRemovedAsInt = Integer.parseInt(hoursToBeRemovedAsString);

			if (tmpTeacher.getTeachingCourse().get(tmpCourse) - hoursToBeRemovedAsInt < 0) {
				Alert alert = new Alert(AlertType.WARNING);
				alert.setContentText("Hours can not be negative.");
				alert.showAndWait();
			} else if (hoursToBeRemovedAsInt < 0) {
				Alert alert = new Alert(AlertType.WARNING);
				alert.setContentText("Removed hours can not be negative.");
				alert.showAndWait();
			} else {

				tmpTeacher.removeHours(
						comboBoxManageTeachersAtCourseListOfCourses.getSelectionModel().getSelectedItem(),
						hoursToBeRemovedAsInt);

				int hoursTaught = tmpTeacher.getTeachingCourse().get(tmpCourse);
				String hoursTaughtAsString = String.valueOf(hoursTaught);
				int totalSalary = hoursTaught * tmpTeacher.getHourlySalary();
				String totalSalaryAsString = String.valueOf(totalSalary);

				if (tmpTeacher.getTeachingCourse().get(tmpCourse) != 0) {

					textFieldHoursToAddOrRemove.clear();

					textAreaManageTeachersAtCourseInformationAboutTeacher.setText("Teacher:\t\t" + tmpTeacher.getName()
							+ "\nCourse:\t\t\t" + tmpCourse + "\nHours taught:\t" + hoursTaughtAsString
							+ "\nHourly salary:\t" + tmpTeacher.getHourlySalary() + "\nTotal salary:\t"
							+ totalSalaryAsString + "\n\n" + hoursToBeRemovedAsInt + " hours were removed.");

				} else {

					textAreaManageTeachersAtCourseInformationAboutTeacher.setText("Teacher:\t\t" + tmpTeacher.getName()
							+ "\nCourse:\t\t\t" + tmpCourse + "\nHours taught:\t" + "Zero");

				}

			}
		}
		textFieldHoursToAddOrRemove.clear();
		listViewInformationAboutDepartment.refresh();

	}

	@FXML
	private void buttonAssignTeacherToCourse_Click(ActionEvent actionEvent) {

		Teacher teacherAtCourse = listViewManageTeachersAtCourseAllTeachers.getSelectionModel().getSelectedItem();
		Course tmpCourse = comboBoxManageTeachersAtCourseListOfCourses.getSelectionModel().getSelectedItem();

		if (teacherAtCourse != null) {

			if (teacherAtCourse.getTitle() == "Lecturer" && tmpCourse.getLevel() == "Third Cycle") {

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(teacherAtCourse.getName() + " is a " + teacherAtCourse.getTitle()
						+ ". Third cycle courses can only be taught by a Professor or Associate Professor");
				alert.showAndWait();
				return;

			} else if (teacherAtCourse.getTitle() == "Assistant Professor" && tmpCourse.getLevel() == "Third Cycle") {
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(teacherAtCourse.getName() + " is a " + teacherAtCourse.getTitle()
						+ ". Third cycle courses can only be taught by a Professor or Associate Professor");
				alert.showAndWait();

				return;
			}

			teacherAtCourse.addTeachingCourse(tmpCourse);
			tmpCourse.getTeachersAtCourse().add(teacherAtCourse);

			listViewManageTeachersAtCourseAllTeachers.refresh();
			listViewManageTeachersAtCourseTeachersAtCourse.refresh();
			listViewTeachersAtCourse.refresh();

		}

	}

	@FXML
	private void buttonRemoveTeacherFromCourse_Click(ActionEvent actionEvent) {

		Teacher teacherAtCourseToBeRemoved = listViewManageTeachersAtCourseTeachersAtCourse.getSelectionModel()
				.getSelectedItem();
		Course tmpCourse = comboBoxManageTeachersAtCourseListOfCourses.getSelectionModel().getSelectedItem();

		if (teacherAtCourseToBeRemoved != null) {

			if (tmpCourse.getResponsibleTeacher().equals(teacherAtCourseToBeRemoved)) {

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setContentText(
						teacherAtCourseToBeRemoved.getName() + " is the responsible teacher for " + tmpCourse.getName()
								+ ". Change responsible teacher for this course before removing the teacher.");
				alert.showAndWait();
				return;

			}

			teacherAtCourseToBeRemoved.removeTeachingCourse(tmpCourse);
			tmpCourse.getTeachersAtCourse().remove(teacherAtCourseToBeRemoved);

			listViewManageTeachersAtCourseAllTeachers.refresh();
			listViewManageTeachersAtCourseTeachersAtCourse.refresh();
			listViewTeachersAtCourse.refresh();

		}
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

	public void initializeApa() {

		// -------------------------------Tab Course-------------------------------

		// Set information in tab course invisible when no option is chosen.
		buttonAddCourse.setVisible(false);
		buttonUpdateCourse.setVisible(false);
		buttonRemoveCourse.setVisible(false);
		labelCourseResponse.setVisible(false);
		labelCourseName.setVisible(false);
		labelCourseCredits.setVisible(false);
		labelCourseLevel.setVisible(false);
		labelCourseResponsibleTeacher.setVisible(false);
		labelTeachersAtCourse.setVisible(false);
		labelCourseCode.setVisible(false);
		labelCourseCodeResponse.setVisible(false);
		comboBoxCourseLevel.setVisible(false);
		comboBoxResponsibleTeacher.setVisible(false);
		textFieldCourseName.setVisible(false);
		textFieldCourseCredits.setVisible(false);
		listViewTeachersAtCourse.setVisible(false);
		textFieldTotalCostsForCourse.setVisible(false);
		labelTotalCostsForCourse.setVisible(false);
		buttonAssignTeacherToCourse.setVisible(false);
		labelDepartmentAtCourse.setVisible(false);
		comboBoxCourseBelongsToDepartment.setVisible(false);

		// Set information in courses table view
		columnCourseName.setCellValueFactory(new PropertyValueFactory<Course, String>("name"));
		columnCourseCode.setCellValueFactory(new PropertyValueFactory<Course, String>("courseCode"));
		columnCourseCredits.setCellValueFactory(new PropertyValueFactory<Course, Double>("courseCredits"));
		columnCourseLevel.setCellValueFactory(new PropertyValueFactory<Course, String>("level"));
		columnCourseResponsibleTeacher
				.setCellValueFactory(new PropertyValueFactory<Course, Teacher>("responsibleTeacher"));
		columnCourseDepartment.setCellValueFactory(new PropertyValueFactory<Course, Department>("department"));
		tableViewCourses.setItems(courseRegister.getListOfCourses());

		tableViewCourses.refresh();

		// Select Course in Table view and get information in text fields (and in
		// listView)
		tableViewCourses.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
			if (newSelection != null) {
				Course selectedCourse = tableViewCourses.getSelectionModel().getSelectedItem();
				textFieldCourseName.setText(selectedCourse.getName());
				double courseCreditsAsDouble = selectedCourse.getCourseCredits();
				String courseCreditsAsString = String.valueOf(courseCreditsAsDouble);
				textFieldCourseCredits.setText(courseCreditsAsString);
				double totalCostsAsDouble = selectedCourse.calculateTotalCostsForCourse(selectedCourse);
				String totalCostsAsString = String.valueOf(totalCostsAsDouble);
				textFieldTotalCostsForCourse.setText(totalCostsAsString);
				labelCourseCode.setText(selectedCourse.getCourseCode());

				comboBoxCourseLevel.setValue(newSelection.getLevel());
				comboBoxResponsibleTeacher.setValue(newSelection.getResponsibleTeacher());
				comboBoxCourseBelongsToDepartment.setValue(newSelection.getDepartment());
				labelCourseCodeResponse.setText(newSelection.getCourseCode());

				listViewTeachersAtCourse.setItems(selectedCourse.getTeachersAtCourse());
				listViewInformationAboutDepartment.refresh();
				tableViewCourses.refresh();

			}
		});

		// Create list of levels in ComboBox in tab Course
		comboBoxCourseLevel.getItems().addAll("First Cycle", "Second Cycle", "Third Cycle");

		// Create list of options to execute in tab Course
		comboBoxOptionsManageCourse.getItems().addAll("Create new course", "Update existing course", "Remove course",
				"Display teachers and costs at a course");

		// Create list of teachers in ComboBox in tab Course
		comboBoxResponsibleTeacher.setItems(teacherRegister.getListOfTeachers());

		// Create list of department in combo box in tab course.
		comboBoxCourseBelongsToDepartment.setItems(departmentRegister.getListOfDepartments());

		// select option in combobox and make visable/invisable items
		comboBoxOptionsManageCourse.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldSelection, newSelection) -> {
					if (newSelection == "Create new course") {

						labelCourseResponse.setVisible(true);
						labelCourseResponse.setText(
								"Please enter course information in \nboxes to the right. All boxes should\n be filled in.\n\nProceed by clicking create.");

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
						labelDepartmentAtCourse.setVisible(true);
						comboBoxCourseBelongsToDepartment.setVisible(true);

						labelCourseCode.setVisible(false);
						labelCourseCodeResponse.setVisible(false);
						buttonAssignTeacherToCourse.setVisible(false);
						labelTeachersAtCourse.setVisible(false);
						listViewTeachersAtCourse.setVisible(false);
						textFieldTotalCostsForCourse.setVisible(false);
						labelTotalCostsForCourse.setVisible(false);
						labelCourseCodeResponse.setVisible(false);
						labelCourseCode.setVisible(false);

						textFieldCourseName.clear();
						textFieldCourseCredits.clear();
						comboBoxCourseLevel.setValue(null);
						comboBoxResponsibleTeacher.setValue(null);

					} else if (newSelection == "Update existing course") {

						labelCourseResponse.setVisible(true);
						labelCourseResponse.setText(
								"Update information in the boxes to \nthe right. \n\nProceed by clicking update.");

						buttonAddCourse.setVisible(false);
						buttonUpdateCourse.setVisible(true);
						buttonRemoveCourse.setVisible(false);
						labelCourseName.setVisible(true);
						labelCourseCredits.setVisible(true);
						labelCourseLevel.setVisible(true);
						labelCourseResponsibleTeacher.setVisible(true);
						labelCourseCode.setVisible(true);
						labelCourseCodeResponse.setVisible(true);
						comboBoxCourseLevel.setVisible(true);
						comboBoxResponsibleTeacher.setVisible(true);
						textFieldCourseName.setVisible(true);
						textFieldCourseCredits.setVisible(true);
						labelDepartmentAtCourse.setVisible(true);
						comboBoxCourseBelongsToDepartment.setVisible(true);

						buttonAssignTeacherToCourse.setVisible(false);
						labelTeachersAtCourse.setVisible(false);
						listViewTeachersAtCourse.setVisible(false);
						textFieldTotalCostsForCourse.setVisible(false);
						labelTotalCostsForCourse.setVisible(false);

					}

				else if (newSelection == "Remove course") {

						labelCourseResponse.setVisible(true);
						labelCourseResponse.setText(
								"Please select the course that you\nwould like to remove from table\nabove.\n\nProceed by clicking remove.");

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
						labelTeachersAtCourse.setVisible(false);
						listViewTeachersAtCourse.setVisible(false);
						textFieldTotalCostsForCourse.setVisible(false);
						labelTotalCostsForCourse.setVisible(false);
						labelCourseCodeResponse.setVisible(false);
						labelCourseCode.setVisible(false);
						labelDepartmentAtCourse.setVisible(false);
						comboBoxCourseBelongsToDepartment.setVisible(false);

					} else if (newSelection == "Display teachers and costs at a course") {
						labelCourseResponse.setText(
								"Select a course in table above. \nTeachers at the chosen course will \nbe shown to the right.");

						labelCourseResponse.setVisible(true);
						textFieldTotalCostsForCourse.setVisible(true);
						labelTotalCostsForCourse.setVisible(true);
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
						comboBoxCourseLevel.setVisible(false);
						comboBoxResponsibleTeacher.setVisible(false);
						textFieldCourseName.setVisible(false);
						textFieldCourseCredits.setVisible(false);
						labelCourseCodeResponse.setVisible(false);
						labelCourseCode.setVisible(false);
						labelDepartmentAtCourse.setVisible(false);
						comboBoxCourseBelongsToDepartment.setVisible(false);

					}

				});

		// -----------------------------Tab Teacher-----------------------------

		// Set information in tab teacher invisible when no option is chosen.
		comboBoxTeacherTitle.setVisible(false);
		comboBoxTeacherDepartment.setVisible(false);
		labelTeacherResponse.setVisible(false);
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

		// Set information in teacher table view
		columnTeacherName.setCellValueFactory(new PropertyValueFactory<Teacher, String>("name"));
		columnTeacherID.setCellValueFactory(new PropertyValueFactory<Teacher, String>("employeeID"));
		columnTeacherTitle.setCellValueFactory(new PropertyValueFactory<Teacher, String>("title"));
		columnTeacherAddress.setCellValueFactory(new PropertyValueFactory<Teacher, String>("address"));
		columnTeacherHourlySalary.setCellValueFactory(new PropertyValueFactory<Teacher, Integer>("hourlySalary"));
		columnTeacherDepartment.setCellValueFactory(new PropertyValueFactory<Teacher, Department>("department"));
		tableViewTeachers.setItems(teacherRegister.getListOfTeachers());

		tableViewTeachers.refresh();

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
						labelTeacherResponse.setVisible(true);
						labelTeacherResponse.setText(
								"Please fill in all relevant information in the \nboxes to the right.\n\nProceed by clicking create.");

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
						labelTeacherResponse.setVisible(true);
						labelTeacherResponse.setText(
								"Please select a teacher in table and make\n your changes in boxes to the right.\n\nProceed by clicking update.");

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
						labelTeacherResponse.setVisible(true);
						labelTeacherResponse.setText(
								"Please select the teacher that you would \nlike remove from the table.\n\nProceed by clicking Remove.");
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

				int teacherSalaryAsInt = selectedTeacher.getHourlySalary();
				String teacherSalaryAsString = String.valueOf(teacherSalaryAsInt);

				textFieldTeacherHourlySalary.setText(teacherSalaryAsString);
				comboBoxTeacherTitle.setValue(selectedTeacher.getTitle());
				comboBoxTeacherDepartment.setValue(selectedTeacher.getDepartment());

			}
		});

		// -----------------------------Tab Department-----------------------------

		// Set information in tab department invisible when no option is chosen.
		labelDepartmentResponse.setVisible(false);
		labelDepartmentName.setVisible(false);
		labelDepartmentAddress.setVisible(false);
		labelDepartmentBudget.setVisible(false);
		buttonCreateDepartment.setVisible(false);
		buttonDeleteDepartment.setVisible(false);
		buttonUpdateDepartment.setVisible(false);
		textFieldDepartmentName.setVisible(false);
		textFieldDepartmentAddress.setVisible(false);
		textFieldDepartmentBudget.setVisible(false);
		textAreaEconomicalInformationAboutDepartment.setVisible(false);

		labelDepartmentListOfCoursesAtDepartment.setVisible(true);
		listViewCoursesAtDepartment.setVisible(true);
		labelDepartmentListOfTeachersAtDepartment.setVisible(true);
		listViewInformationAboutDepartment.setVisible(true);

		// Department table view
		columnDepartmentName.setCellValueFactory(new PropertyValueFactory<Department, String>("name"));
		columnDepartmentAddress.setCellValueFactory(new PropertyValueFactory<Department, String>("address"));
		columnDepartmentBudget.setCellValueFactory(new PropertyValueFactory<Department, Double>("budget"));
		tableViewDepartments.setItems(departmentRegister.getListOfDepartments());

		tableViewDepartments.refresh();

		comboBoxOptionsManageDepartment.getItems().addAll("Create new department", "Update existing department",
				"Remove department", "Display economical information");

		// Select teacher in Table view and get information in text fields and text area

		tableViewDepartments.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldDepartment, newDepartment) -> {
					if (newDepartment != null) {

						listViewInformationAboutDepartment.setItems(newDepartment.getEmployedTeachers());
						listViewCoursesAtDepartment.setItems(newDepartment.getCoursesAtDepartment());

						textFieldDepartmentName.setText(newDepartment.getName());
						textFieldDepartmentAddress.setText(newDepartment.getAddress());
						double departmentBudgetAsDouble = newDepartment.getBudget();
						String departmentBudgetAsString = String.valueOf(departmentBudgetAsDouble);
						textFieldDepartmentBudget.setText(departmentBudgetAsString);

						double totalCostsAtDepartmentAsDouble = newDepartment
								.calculateTotalCostsForDepartment(newDepartment);
						String totalCostsAtDepartmentAsString = String.valueOf(totalCostsAtDepartmentAsDouble);

						double averageCostsForAllDepartments = departmentRegister.calculateTotalCostsForAllDepartments(
								newDepartment) / departmentRegister.getListOfDepartments().size();
						String averageCostsForAllDepartmentsAsString = String.valueOf(averageCostsForAllDepartments);

						double firstCycleCoursesCosts = newDepartment
								.calculateTotalCostsForFirstCycleCoursesAtDepartment(newDepartment);
						String firstCycleCoursesCostsAsString = String.valueOf(firstCycleCoursesCosts);

						double secondCycleCoursesCosts = newDepartment
								.calculateTotalCostsForSecondCycleCoursesAtDepartment(newDepartment);
						String secondCycleCoursesCostsAsString = String.valueOf(secondCycleCoursesCosts);

						double thirdCycleCoursesCosts = newDepartment
								.calculateTotalCostsForThirdCycleCoursesAtDepartment(newDepartment);
						String thirdCycleCoursesCostsAsString = String.valueOf(thirdCycleCoursesCosts);

						textAreaEconomicalInformationAboutDepartment.setText("Department:\t" + newDepartment.getName()
								+ "\n______________________________\n\nTOTAL COSTS FOR:\nfirst cycle courses:\t\t\t"
								+ firstCycleCoursesCostsAsString + "\nsecond cycle courses:\t\t"
								+ secondCycleCoursesCostsAsString + "\nthird cycle courses:\t\t\t"
								+ thirdCycleCoursesCostsAsString + "\n\nall courses:\t\t\t\t\t"
								+ totalCostsAtDepartmentAsString
								+ "\n______________________________\n\naverage cost for department:\t"
								+ averageCostsForAllDepartmentsAsString + "\nmedian hourly salary for department:\t"
								+ newDepartment.calculateMedianSalary(newDepartment));

					}
				});

		comboBoxOptionsManageDepartment.getSelectionModel().selectedItemProperty()
				.addListener((obs, oldSelection, newSelection) -> {
					if (newSelection == "Create new department") {

						labelDepartmentListOfTeachersAtDepartment.setVisible(true);
						listViewInformationAboutDepartment.setVisible(true);
						labelDepartmentListOfCoursesAtDepartment.setVisible(true);
						listViewCoursesAtDepartment.setVisible(true);
						labelDepartmentName.setVisible(true);
						labelDepartmentAddress.setVisible(true);
						labelDepartmentBudget.setVisible(true);
						buttonCreateDepartment.setVisible(true);
						textFieldDepartmentName.setVisible(true);
						textFieldDepartmentAddress.setVisible(true);
						textFieldDepartmentBudget.setVisible(true);
						labelDepartmentResponse.setVisible(true);
						labelDepartmentResponse.setText("Please fill in the boxes below.\nProceed by clicking create.");

						buttonDeleteDepartment.setVisible(false);
						buttonUpdateDepartment.setVisible(false);
						textAreaEconomicalInformationAboutDepartment.setVisible(false);

						textFieldDepartmentName.clear();
						textFieldDepartmentAddress.clear();
						textFieldDepartmentBudget.clear();

					} else if (newSelection == "Update existing department") {

						labelDepartmentListOfTeachersAtDepartment.setVisible(true);
						listViewInformationAboutDepartment.setVisible(true);
						labelDepartmentListOfCoursesAtDepartment.setVisible(true);
						listViewCoursesAtDepartment.setVisible(true);
						labelDepartmentName.setVisible(true);
						labelDepartmentAddress.setVisible(true);
						labelDepartmentBudget.setVisible(true);
						buttonUpdateDepartment.setVisible(true);
						textFieldDepartmentName.setVisible(true);
						textFieldDepartmentAddress.setVisible(true);
						textFieldDepartmentBudget.setVisible(true);
						labelDepartmentResponse.setVisible(true);
						labelDepartmentResponse.setText(
								"Please select a department in table above\nand make the necessary changes. \nProceed by clicking update.");

						buttonCreateDepartment.setVisible(false);
						buttonDeleteDepartment.setVisible(false);

						textAreaEconomicalInformationAboutDepartment.setVisible(false);

					} else if (newSelection == "Remove department") {

						labelDepartmentListOfTeachersAtDepartment.setVisible(true);
						listViewInformationAboutDepartment.setVisible(true);
						labelDepartmentListOfCoursesAtDepartment.setVisible(true);
						listViewCoursesAtDepartment.setVisible(true);
						labelDepartmentResponse.setVisible(true);
						labelDepartmentResponse.setText(
								"Please select the department you wish \nto remove in table above.\n\nProceed by clicking remove.");

						labelDepartmentName.setVisible(false);
						labelDepartmentAddress.setVisible(false);
						labelDepartmentBudget.setVisible(false);
						buttonCreateDepartment.setVisible(false);
						buttonDeleteDepartment.setVisible(true);
						buttonUpdateDepartment.setVisible(false);
						textFieldDepartmentName.setVisible(false);
						textFieldDepartmentAddress.setVisible(false);
						textFieldDepartmentBudget.setVisible(false);
						textAreaEconomicalInformationAboutDepartment.setVisible(false);

					} else if (newSelection == "Display economical information") {

						textAreaEconomicalInformationAboutDepartment.setVisible(true);
						labelDepartmentResponse.setVisible(true);
						labelDepartmentResponse.setText("Economical information is displayed in the box to the right.");

						labelDepartmentName.setVisible(false);
						labelDepartmentAddress.setVisible(false);
						labelDepartmentBudget.setVisible(false);
						buttonCreateDepartment.setVisible(false);
						buttonDeleteDepartment.setVisible(false);
						buttonUpdateDepartment.setVisible(false);
						textFieldDepartmentName.setVisible(false);
						textFieldDepartmentAddress.setVisible(false);
						textFieldDepartmentBudget.setVisible(false);
						labelDepartmentListOfTeachersAtDepartment.setVisible(false);
						listViewInformationAboutDepartment.setVisible(false);
						labelDepartmentListOfCoursesAtDepartment.setVisible(false);
						listViewCoursesAtDepartment.setVisible(false);

					}
				});

		// --------------------- Tab Manage teachers at course-------------------

		// Set information in tab manage teachers at course invisible when no option is
		// chosen.
		comboBoxManageTeachersAtCourseListOfCourses.setVisible(true);
		labelCourseInformation.setVisible(true);
		listViewManageTeachersAtCourseTeachersAtCourse.setVisible(true);
		labelTeacherInformation.setVisible(true);

		labelEditTeachingHours.setVisible(false);
		labelCourseCodeInManageTeachersAtCourse.setVisible(false);
		labelAllTeachersInTabTeachersAtCourse.setVisible(false);
		buttonAddTeachingHours.setVisible(false);
		buttonRemoveTeachingHours.setVisible(false);
		buttonAssignTeacherToCourse.setVisible(false);
		buttonRemoveTeacherFromCourse.setVisible(false);
		listViewManageTeachersAtCourseAllTeachers.setVisible(false);
		textFieldHoursToAddOrRemove.setVisible(false);
		textAreaManageTeachersAtCourseInformationAboutTeacher.setVisible(false);
		comboBoxOptionsManageTeachersAtCourse.setVisible(false);

		comboBoxOptionsManageTeachersAtCourse.getItems().addAll("Manage teacher at course", "Manage teaching hours");

		// List of teachers in ComboBox in tab manage teachers at course
		comboBoxManageTeachersAtCourseListOfCourses.setItems(courseRegister.getListOfCourses());

		comboBoxManageTeachersAtCourseListOfCourses.getSelectionModel().selectedItemProperty()
				.addListener((obsCourse, oldCourse, newCourse) -> {
					if (newCourse != null) {
						listViewManageTeachersAtCourseTeachersAtCourse.setItems(newCourse.getTeachersAtCourse());

						labelCourseCodeInManageTeachersAtCourse.setText("Course code: " + newCourse.getCourseCode());

						comboBoxOptionsManageTeachersAtCourse.setVisible(true);

					}
					// när display teachers at course väljs som option
					comboBoxOptionsManageTeachersAtCourse.getSelectionModel().selectedItemProperty()
							.addListener((obs, oldSelection, newSelection) -> {

								if (newSelection == "Manage teacher at course") {

									labelCourseInformation.setVisible(true);
									comboBoxManageTeachersAtCourseListOfCourses.setVisible(true);
									labelCourseCodeInManageTeachersAtCourse.setVisible(true);
									listViewManageTeachersAtCourseAllTeachers.setVisible(true);
									listViewManageTeachersAtCourseTeachersAtCourse.setVisible(true);
									buttonAssignTeacherToCourse.setVisible(true);
									buttonRemoveTeacherFromCourse.setVisible(true);
									labelAllTeachersInTabTeachersAtCourse.setVisible(true);
									labelTeacherInformation.setVisible(true);
									labelTeacherInformation.setText("Teachers at course");

									textFieldHoursToAddOrRemove.setVisible(false);
									buttonRemoveTeachingHours.setVisible(false);
									buttonAddTeachingHours.setVisible(false);
									textFieldHoursToAddOrRemove.setVisible(false);
									labelEditTeachingHours.setVisible(false);
									textAreaManageTeachersAtCourseInformationAboutTeacher.setVisible(false);

									// Create list of teachers in listView
									listViewManageTeachersAtCourseAllTeachers
											.setItems(teacherRegister.getListOfTeachers());

								} else if (newSelection == "Manage teaching hours") {

									labelTeacherInformation.setVisible(false);
									labelCourseInformation.setVisible(false);
									labelCourseCodeInManageTeachersAtCourse.setVisible(false);
									labelAllTeachersInTabTeachersAtCourse.setVisible(false);
									buttonAssignTeacherToCourse.setVisible(false);
									buttonRemoveTeacherFromCourse.setVisible(false);
									comboBoxManageTeachersAtCourseListOfCourses.setVisible(false);
									listViewManageTeachersAtCourseAllTeachers.setVisible(false);

									buttonAddTeachingHours.setVisible(true);
									buttonRemoveTeachingHours.setVisible(true);
									textFieldHoursToAddOrRemove.setVisible(true);
									labelEditTeachingHours.setVisible(true);
									labelTeacherInformation.setVisible(true);
									labelCourseInformation.setVisible(true);
									comboBoxManageTeachersAtCourseListOfCourses.setVisible(true);
									listViewManageTeachersAtCourseTeachersAtCourse.setVisible(true);
									labelCourseCodeInManageTeachersAtCourse.setVisible(true);
									textAreaManageTeachersAtCourseInformationAboutTeacher.setVisible(true);

									labelTeacherInformation.setText("Please select a teacher:");

								}

								listViewManageTeachersAtCourseTeachersAtCourse.getSelectionModel()
										.selectedItemProperty().addListener((obsTeacher, oldTeacher, newTeacher) -> {
											if (newTeacher != null) {

												int hoursTaught = newTeacher.getTeachingCourse().get(newCourse);
												String hoursTaughtAsString = String.valueOf(hoursTaught);
												int totalSalary = hoursTaught * newTeacher.getHourlySalary();
												String totalSalaryAsString = String.valueOf(totalSalary);

												if (newTeacher.getTeachingCourse().get(newCourse) != 0) {

													textFieldHoursToAddOrRemove.clear();

													textAreaManageTeachersAtCourseInformationAboutTeacher.setText(
															"Teacher:\t\t" + newTeacher.getName() + "\nCourse:\t\t\t"
																	+ newCourse + "\nHours taught:\t"
																	+ hoursTaughtAsString + "\nHourly salary:\t"
																	+ newTeacher.getHourlySalary() + "\nTotal salary:\t"
																	+ totalSalaryAsString);

												} else {

													textAreaManageTeachersAtCourseInformationAboutTeacher.setText(
															"Teacher:\t\t" + newTeacher.getName() + "\nCourse:\t\t\t"
																	+ newCourse + "\nHours taught:\t" + "Zero");

												}
											}

										});

							});

				});

	}
}
