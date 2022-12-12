package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Courses {
	
	//Funkar courses?
	//typ tror jag

	private ObservableList<Teachers> listOfTeacherAtCourse = FXCollections.observableArrayList();
	private ObservableList<Courses> listOfCourses = FXCollections.observableArrayList();
	private ObservableList<Courses> listOfCoursesAtDepartment = FXCollections.observableArrayList();

	private String courseCode;
	private String name;
	private double credits;
	private String level;

	// getters and setters

	public String getCourseCode() {
		return courseCode;

	}

	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getCredits() {
		return credits;
	}

	public void setCredits(double credits) {
		this.credits = credits;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	// Methods

	public void creatCourse(Courses course) {
		this.listOfCourses.add(course);
	}
	
	public void deleteCourse(Courses course) {
		this.listOfCourses.remove(course);
	}
	
	public void createCourseAtDepartment(Courses course) {
		this.listOfCoursesAtDepartment.add(course);
	}
	
	public void deleteCourseAtDepartment(Courses course) {
		this.listOfCoursesAtDepartment.remove(course);
	}

	public void readCourse() {

	}

	public void updateCourse() {

	}
	
	public void addTeacherToCourse(Teachers teacher) {
		this.listOfTeacherAtCourse.add(teacher);
		
	}
	
	public void deleteTeacherToCourse(Teachers teacher) {
		this.listOfTeacherAtCourse.add(teacher);
	}


}

