package application;
	
import classes.Course;
import classes.CourseRegister;
import classes.Department;
import classes.DepartmentRegister;
import classes.Teacher;
import classes.TeacherRegister;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			
			
			TeacherRegister teacherRegister = new TeacherRegister();
			CourseRegister courseRegister = new CourseRegister();
			DepartmentRegister departmentRegister = new DepartmentRegister();
			
		
			
			//Test Data DepartmentRegister
			Department d1 = new Department("Economic Department", "Sölvegatan 22", 150000);
			Department d2 = new Department("Technological Department", "Magistratväge 36", 125000);
			Department d3 = new Department("Mathematical Department", "Skolgatan 54", 80000);

			departmentRegister.addDepartment(d1);
			departmentRegister.addDepartment(d2);
			departmentRegister.addDepartment(d3);

			//Test Data TeacherRegister
			Teacher t1 = new Teacher("Felix", "1", "Ullis 12a", "Asssistant professor", 100, d1);
			Teacher t2 = new Teacher("Rosa", "2", "VGs 12", "Professor", 160, d2);
			Teacher t3 = new Teacher("Markus", "3", "Finagatan 232", "Professor", 180, d3);
		
			teacherRegister.addTeacher(t1);
			teacherRegister.addTeacher(t2);
			teacherRegister.addTeacher(t3);

			
			//Test Data CourseRegister
			
			Course c1 = new Course("SYSA21", "Modellering", 7.5, "First Cycle");
			Course c2 = new Course("INFJ34", "Meknanik", 30, "Second Cycle");
			Course c3 = new Course("HDJK09", "Linalgen", 15, "Third Cycle");

			courseRegister.addCourse(c1);
			courseRegister.addCourse(c2);
			courseRegister.addCourse(c3);

			
			AnchorPane root = (AnchorPane)FXMLLoader.load(getClass().getResource("ApplicationCode.fxml"));
			Scene scene = new Scene(root,700,700);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}

	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
