package application;

import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.ResourceBundle;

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

			// Test Data Department register
			Department d1 = new Department("Economical department", "Sölvegatan 22", 150000);
			Department d2 = new Department("Technological department", "Magistratvägen 36", 125000);
			Department d3 = new Department("English department", "Skolgatan 54", 80000);

			// Test Data teacher register
			Teacher t1 = new Teacher("Felix Segui", "Ullis 12a", "Associate Professor", 100, d1);		
			Teacher t2 = new Teacher("Rosie Smith", "VGs 12", "Professor", 160, d2);
			Teacher t3 = new Teacher("Wednesday Addams", "Finagatan 232", "Professor", 180, d3);
			Teacher t4 = new Teacher("Bob William", "Storvägen 99","Assistant Professor", 120, d2);

			// Test Data CourseRegister
			Course c1 = new Course("Mathematics", 7.5, "First Cycle", t1, d1);
			Course c2 = new Course("English literature", 4, "Second Cycle", t2, d1);
			Course c3 = new Course("Sociology", 6, "Third Cycle", t3, d3);
			Course c4 = new Course("Economic history", 7.5, "First Cycle", t4, d2);
			Course c5 = new Course("Harry Potter science", 5, "First Cycle", t4, d1);
			
			//addCourse to department (should be compared with course register)
			d1.getCoursesAtDepartment().add(c1);
			d1.getCoursesAtDepartment().add(c2);
			d3.getCoursesAtDepartment().add(c3);
			d2.getCoursesAtDepartment().add(c4);
			d1.getCoursesAtDepartment().add(c5);

			//add teacher to department (should be compared with teacher register)
			d1.getEmployedTeachers().add(t1);
			d2.getEmployedTeachers().add(t2);
			d3.getEmployedTeachers().add(t3);
			d3.getEmployedTeachers().add(t4);
			
			
			// create employee ID for teachers
			t1.createEmployeeID();
			t2.createEmployeeID();
			t3.createEmployeeID();
			t4.createEmployeeID();
			
			
			// Add department to list of departments
			departmentRegister.getListOfDepartments().add(d1);
			departmentRegister.getListOfDepartments().add(d2);
			departmentRegister.getListOfDepartments().add(d3);
			

			// Add teacher to list of teachers
			teacherRegister.getListOfTeachers().add(t1);
			teacherRegister.getListOfTeachers().add(t2);
			teacherRegister.getListOfTeachers().add(t3);
			teacherRegister.getListOfTeachers().add(t4);

			//Add teacher to list of teachers teaching courses. Blir det konstigt om man lägger till både här och i nästa 
			t1.addTeachingCourse(c1);
			t2.addTeachingCourse(c1);
			t1.addTeachingCourse(c3);
			t3.addTeachingCourse(c1);
			t4.addTeachingCourse(c4);
			t4.addTeachingCourse(c2);
			t3.addTeachingCourse(c3);
			t4.addTeachingCourse(c5);
			
			//Add course to list of courses being taught by teachers
			c1.getTeachersAtCourse().add(t1);
			c1.getTeachersAtCourse().add(t2);
			c3.getTeachersAtCourse().add(t1);
			c1.getTeachersAtCourse().add(t3);
			c4.getTeachersAtCourse().add(t4);
			c2.getTeachersAtCourse().add(t4);
			c3.getTeachersAtCourse().add(t3);
			c5.getTeachersAtCourse().add(t4);

			//Add courses to list of courses (should be compared to list of courses being taught by teachers)
			courseRegister.getListOfCourses().add(c1);
			courseRegister.getListOfCourses().add(c2);
			courseRegister.getListOfCourses().add(c3);
			courseRegister.getListOfCourses().add(c4);
			courseRegister.getListOfCourses().add(c5);

			//add responsible teacher to course
			c1.setResponsibleTeacher(t1);
			c2.setResponsibleTeacher(t4);
			c3.setResponsibleTeacher(t3);
			c4.setResponsibleTeacher(t4);
			c5.setResponsibleTeacher(t4);

			//set responsible teacher to course behövs den verkligen, när vi sätter responsible teacher precis ovanför?
			t1.getResponsibleTeacher().add(c1);
			t2.getResponsibleTeacher().add(c2);
			t3.getResponsibleTeacher().add(c3);
			t4.getResponsibleTeacher().add(c2);
			t4.getResponsibleTeacher().add(c5);

			FXMLLoader contosoLoader = new FXMLLoader(getClass().getResource("ApplicationCode.fxml"));
			AnchorPane root = new AnchorPane();
			root.getChildren().add(contosoLoader.load());
			OpenController openController = contosoLoader.getController();
			openController.setTeacherRegister(teacherRegister);
			openController.setCourseRegister(courseRegister);
			openController.setDepartmentRegister(departmentRegister);
			openController.initializeApa();

			Scene scene = new Scene(root, 800, 590);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {

		launch(args);
	}
}
