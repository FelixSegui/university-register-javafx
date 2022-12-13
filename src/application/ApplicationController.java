package application;

import java.io.IOException;

import classes.Course;
import classes.Department;
import classes.Teacher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Modality;
import javafx.stage.Stage; 


public class ApplicationController {
	
	@FXML
	public void btnOpenCourses_Click(ActionEvent actionEvent) throws IOException {

		Parent root = FXMLLoader.load(getClass().getResource("OpenCourses.fxml"));
		
		Scene scene = new Scene(root);
		Stage primaryStage = new Stage(); 
		
		primaryStage.setTitle("Courses");
		primaryStage.setScene(scene);
		
		//Specify the modality
		primaryStage.initModality(Modality.APPLICATION_MODAL);
		primaryStage.show();
		
	}
		
	@FXML
	public void btnOpenTeachers_Click(ActionEvent actionEvent) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("OpenTeachers.fxml"));
		
		Scene scene = new Scene(root);
		Stage primaryStage = new Stage(); 
		
		primaryStage.setTitle("Teachers");
		primaryStage.setScene(scene);
		
		//Specify the modality
		primaryStage.initModality(Modality.APPLICATION_MODAL);
		primaryStage.show();
	
	}
	
	@FXML
	public void btnOpenDepartments_Click(ActionEvent actionEvent) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("OpenDepartments.fxml"));
		
		Scene scene = new Scene(root);
		Stage primaryStage = new Stage(); 
		
		primaryStage.setTitle("Departments");
		primaryStage.setScene(scene);
		
		//Specify the modality
		primaryStage.initModality(Modality.APPLICATION_MODAL);
		primaryStage.show();
		
	}	
}
//Markus
