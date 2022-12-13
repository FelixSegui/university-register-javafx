package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TeacherRegister {
	private ObservableList<Teacher> listOfTeachers = FXCollections.observableArrayList();

	public TeacherRegister() {


		
		Department economicDepartment = new Department("Economic Department", "Finavägen 2", 150000);
		Department technologicalDepartment = new Department("Technological Department", "Coolavägen 23", 200000);
		Department MathematicalDepartment = new Department("Mathematical Department", "Supervägen 21", 80000);

		
		Teacher teacher1 = new Teacher("Felix", "1", "Ulrikedalsvägen 12a", "Lecturer", 100, economicDepartment);
		teacher1.getEmployeeID();
		
	
		Teacher teacher2 = new Teacher("Rosa", "2", "Ulrikedalsgatan 18a", "Associate Professor", 150, technologicalDepartment);
		teacher2.getEmployeeID();
		
		Teacher teacher3 = new Teacher("Marcus", "3", "Lyckligagatan 32", "Professor", 150, MathematicalDepartment);
		teacher3.getEmployeeID();
		
		listOfTeachers.add(teacher1);
		listOfTeachers.add(teacher2);
		listOfTeachers.add(teacher3);
	}

	
	//Getters and setters
		public void creatTeacher(Teacher teacher) {
		this.listOfTeachers.add(teacher);
	}

	public ObservableList<Teacher> getListOfTeachers() {
		return listOfTeachers;
	}

	
	// Methods

	public void setListOfTeachers(ObservableList<Teacher> listOfTeachers) {
		this.listOfTeachers = listOfTeachers;
	}


	public void readTeacher() {

	}

	public void updateTeacher() {

	}

	public void deleteTeacher(Teacher teacher) {
		this.listOfTeachers.remove(teacher);
	}

}
