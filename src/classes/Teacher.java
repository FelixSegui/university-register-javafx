package classes;

<<<<<<< Updated upstream
=======
import java.lang.reflect.Array;
import java.util.HashMap;

>>>>>>> Stashed changes
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Teacher {

	private String name;
	private String employeeID;
	private String address;
	private String title;
<<<<<<< Updated upstream
	private double hourlySalery;
	private ObservableList<Course> teaching = FXCollections.observableArrayList();
	
=======
	private double hourlySalary;
	private Department department;
//Kanske overrida nånting
	
	
	private ObservableList<Course> responsibleTeacher = FXCollections.observableArrayList();
	
	private HashMap<Course, Integer> teachingCourse;
	
>>>>>>> Stashed changes

//constructors
	public Teacher(String name, String employeeID, String address, String title, double hourlySalery) {

	private Department department;
	private ObservableList<Course> teaching = FXCollections.observableArrayList();

//constructors
	public Teacher(String name, String employeeID, String address, String title, double hourlySalery,
			Department department) {
		this.name = name;
		this.employeeID = employeeID;
		this.address = address;
		this.title = title;
		this.hourlySalery = hourlySalery;


		this.department = department;
<<<<<<< Updated upstream

	}

=======
		this.teachingCourse = new HashMap<Course, Integer>();
	}

	public void addTeachingCourse(Course teachingCourse) {
		this.teachingCourse.put(teachingCourse, 0);
	}
	public void addHours(Course course, int hours) {
		int pastHours = teachingCourse.get(course);
		this.teachingCourse.put(course, pastHours + hours);
	}
	
>>>>>>> Stashed changes
	// Getters and setters

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(String employeeID) {
		this.employeeID = employeeID;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getTitel() {
		return title;
	}

	public void setTitel(String titel) {

	public String getTitle() {
		return title;
	}

	public void setTitle(String titel) {
		this.title = titel;
	}

	public double getHourlySalery() {
		return hourlySalery;
	}

	public void setHourlySalery(double hourlySalery) {
		this.hourlySalery = hourlySalery;
	}
	
	public 


	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;

<<<<<<< Updated upstream
	public ObservableList<Course> getTeaching() {
		return teaching;
=======
	}

	public ObservableList<Course> getResponsibleTeacher() {
		return responsibleTeacher;
>>>>>>> Stashed changes
	}
}
