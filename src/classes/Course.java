package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Course {

	private ObservableList<Teacher> listOfTeacherAtCourse = FXCollections.observableArrayList();

	private ObservableList<Teacher> responsibleTeacher = FXCollections.observableArrayList();

	private String courseCode;
	private String name;
	private double credits;
	private String level;
	private Teacher responsible;
	private Teacher teaching;
	private Teacher teaching;
	private Teacher responsible;

	public Course(String courseCode, String name, double credits, String level) {
		this.courseCode = courseCode;
		this.name = name;
		this.credits = credits;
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


	public Teacher getTeaching() {
		return teaching;
	}

	public void setTeaching(Teacher teaching) {
		this.teaching = teaching;
	}

	public Teacher getResponsible() {
		return responsible;
	}

	public void setResponsible(Teacher responsible) {
		this.responsible = responsible;

	}

	// Methods


	/*
	 * Dessa funktioner ska vara direkt kopplade till knapparna
	 *
	 * public void addTeacherToCourse(Teacher teacher) {
	 * this.listOfTeacherAtCourse.add(teacher);
	 * }
	 * 
	 * public void addResponsibleTeacher(Teacher responsibleTeacher) {
	 * this.responsibleTeacher.add(responsibleTeacher); }
	 * 
	 * public Teacher findResponsibleTeacher(String employeeID) { for (Teacher
	 * responsibleTeacher : responsibleTeacher) { if
	 * (responsibleTeacher.getEmployeeID().equals(employeeID)); return
	 * responsibleTeacher;
	 * 
	 * } return null; }
	 */


}
