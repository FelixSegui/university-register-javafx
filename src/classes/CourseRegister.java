package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CourseRegister {

	private ObservableList<Course> listOfCourses = FXCollections.observableArrayList();

	// Getters
	public ObservableList<Course> getListOfCourses() {
		return listOfCourses;
	}

	// Methods
	public void addCourse(Course course) {

		this.listOfCourses.add(course);
	}

	public void deleteCourse(Course course) {
		this.listOfCourses.remove(course);
	}

	public Course findCourseByCourseCode(String courseCode) {
		for (Course tmpCourse : listOfCourses) {
			if (tmpCourse.getCourseCode().equals(courseCode)) {
				return tmpCourse;

			}
		}
		return null;
	}

	public void updateCourse(String courseCode, String name, double credits, String level, Teacher responsibility, Department department) {

		Course course = findCourseByCourseCode(courseCode);
		course.setName(name);
		course.setCredits(credits);
		course.setLevel(level);
		course.setResponsibleTeacher(responsibility);
		course.setDepartment(department);
	
	}
}
