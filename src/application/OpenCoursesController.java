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
		
		
	
		CourseRegister c21 = new CourseRegister();
		
		
		
		columnCourseName.setCellValueFactory(new PropertyValueFactory<Course, String> ("name"));
		columnCourseCode.setCellValueFactory(new PropertyValueFactory<Course, String> ("courseCode"));
		columnCourseCredits.setCellValueFactory(new PropertyValueFactory<Course, Integer> ("credits"));
		
		
		tableViewCourses.setItems(c21.getListOfCourses());
	
	//ComboBox Teacher
		
		comboBoxLevel.getItems().addAll("First Cycle", "Second Cycle", "Third Cycle");
		
	}
		

}
