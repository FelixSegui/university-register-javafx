package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CourseRegister {

	private ObservableList<Course> listOfCourses = FXCollections.observableArrayList();

	public CourseRegister() {

		
		Course economics = new Course("001", "Economics", 15, "First Cycle");
		Course systemanalysis = new Course("002", "System analysis", 7.5, "First Cycle");
		Course accounting = new Course("003", "Accounting", 5, "Second Cycle");
		
		listOfCourses.add(economics);
		listOfCourses.add(systemanalysis);
		listOfCourses.add(accounting);
		
		//set responsible teachers & set teaching teachers
		

		listOfCourses.add(new Course("2", "SYSA22", 15, "second cycle"));
		listOfCourses.add(new Course("3", "SYSA23", 7.5, "third cycle"));

		Course ekonomi = new Course("1", "SYSA21", 30, "first cycle");
		listOfCourses.add(ekonomi);

	}

	// Getters and setters
	public ObservableList<Course> getListOfCourses() {
		return listOfCourses;
	}

	public void setListOfCourses(ObservableList<Course> listOfCourses) {
		this.listOfCourses = listOfCourses;
	}

	// Methods
	public void createCourse(Course course) {
		
		this.listOfCourses.add(course);
	}

	public void deleteCourse(Course course) {
		this.listOfCourses.remove(course);
	}

	public void readCourse() {

	}

	public void updateCourse() {

	}

}
