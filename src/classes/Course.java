package classes;

import java.util.HashMap;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Course {

	private String courseCode;
	private String name;
	private double courseCredits;
	private String level;
	private Teacher responsibleTeacher;
	private Department department;

	private ObservableList<Teacher> teachersAtCourse = FXCollections.observableArrayList();

	public Course(String name, double courseCredits, String level, Teacher responsibleTeacher, Department department) {
		this.courseCode = createCourseCode();
		this.name = name;
		this.courseCredits = courseCredits;
		this.level = level;
		this.responsibleTeacher = responsibleTeacher;
		this.department = department;

	}

	// Methods
	public String createCourseCode() {

		int min = 1000;
		int max = 9999;

		int x = (int) (Math.random() * ((max - min) + 1) + min);
		String courseCode = x + " ";
		return courseCode;
	}

	public double calculateTotalCostsForCourse(Course course) {

		double costForCourse = 0;
		for (Teacher costsPerTeacher : teachersAtCourse) {
			costForCourse += costsPerTeacher.calculateTotalSalary(course);
		}
		return costForCourse;
	}

	public int calculateHoursForCourse() {
		int hoursAtCourse = 0;
		for (Teacher tmpTeacher : teachersAtCourse) {
			hoursAtCourse += tmpTeacher.getHoursWorked();
		}
		return hoursAtCourse;
	}

	public int calculateTotalHourlySalaryAtCourse() {
		int hourlySalary = 0;
		for (Teacher tmpTeacher : teachersAtCourse) {
			if(tmpTeacher.getHoursWorked() == 0) {
				hourlySalary += 0;
			}
			else{hourlySalary += tmpTeacher.getHourlySalary();

			}
		}
		return hourlySalary;
	}

	@Override
	public String toString() {
		return this.getName();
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

	public void setCredits(double courseCredits) {
		this.courseCredits = courseCredits;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public Teacher getResponsibleTeacher() {
		return responsibleTeacher;
	}

	public void setResponsibleTeacher(Teacher responsibleTeacher) {
		this.responsibleTeacher = responsibleTeacher;

	}

	public ObservableList<Teacher> getTeachersAtCourse() {
		return teachersAtCourse;
	}

	public void setTeachersAtCourse(ObservableList<Teacher> teachersAtCourse) {
		this.teachersAtCourse = teachersAtCourse;
	}


	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Teacher teacher) {
		this.department = teacher.getDepartment();

	}



}
