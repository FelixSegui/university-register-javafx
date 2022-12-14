package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Course {

	private String courseCode;
	private String name;
	private double courseCredits;
	private String level;
	private Teacher responsible;
	

	private ObservableList<Teacher> teachersAtCourse = FXCollections.observableArrayList();



	public Course(String courseCode, String name, double credits, String level) {
		this.courseCode = courseCode;
		this.name = name;
		this.courseCredits = credits;
		this.level = level;

	}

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

	public double getCourseCredits() {
		return courseCredits;
	}

	public void setCredits(double credits) {
		this.courseCredits = credits;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public Teacher getResponsible() {
		return responsible;
	}

	public void setResponsible(Teacher responsible) {
		this.responsible = responsible;

	}

	public ObservableList<Teacher> getTeachersAtCourse() {
		return teachersAtCourse;
	}

	
}
