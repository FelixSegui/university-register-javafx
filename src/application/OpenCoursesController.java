package application;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import classes.Course;
import classes.Teacher;
import classes.CourseRegister;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;

public class OpenCoursesController implements Initializable {
	
	
	
	//Courses tableview
	@FXML
	private TableView<Course> tableViewCourses;
	
	@FXML
	private TableColumn<Course, String> columnCourseName;
	
	@FXML
	private TableColumn<Course, String> columnCourseCode;
	
	@FXML
	private TableColumn<Course, Integer> columnCourseCredits;
	
	@FXML
	private TableColumn<Course, String> columnLevel;
	
	@FXML
	private TableColumn<Course, String> columnResponsibleTeacher;
	
	@FXML
	private TextField textFieldCourseName;
	
	@FXML
	private TextField textFieldCourseCredits;
	
	@FXML
	private ComboBox<String> comboBoxLevel;
	
	@FXML
	private ComboBox<Teacher> comboBoxTeacher;
	
	@Override
	public void initialize(URL url, ResourceBundle resourceBundle) {
	
	
		//TableView Courses
	
		CourseRegister courses = new CourseRegister();
		
		columnCourseName.setCellValueFactory(new PropertyValueFactory<Course, String> ("name"));
		columnCourseCode.setCellValueFactory(new PropertyValueFactory<Course, String> ("courseCode"));
		columnCourseCredits.setCellValueFactory(new PropertyValueFactory<Course, Integer> ("credits"));
		columnLevel.setCellValueFactory(new PropertyValueFactory<Course, String> ("level"));
		
		tableViewCourses.setItems(courses.getListOfCourses());
	
	//ComboBox Teacher
		
		comboBoxLevel.getItems().addAll("First Cycle", "Second Cycle", "Third Cycle");
	}
	//Add course button
		@FXML
		private void buttonAddCourse_Click(ActionEvent actionEvent) {
			String courseName = textFieldCourseName.getText();
			String creditsAsString = textFieldCourseCredits.getText();
			String level = comboBoxLevel.getSelectionModel().getSelectedItem();
			
			double credits = Double.parseDouble(creditsAsString);
			
			tableViewCourses.refresh();
			
		}
		
	}
		
}

