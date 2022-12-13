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
	private ComboBox<Course> comboBoxLevel;
	
	@FXML
	private ComboBox<Teacher> comboBoxTeacher;
	
	
	
	@Override
	public void initialize(URL url, ResourceBundle resouceBundle) {
	
		columnCourseName.setCellValueFactory(new PropertyValueFactory<Course, String> ("name"));
		
		tableViewCourses.setItems(courseData);
	}
}
