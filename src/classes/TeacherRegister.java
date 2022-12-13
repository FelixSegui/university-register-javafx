package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TeacherRegister {
	private ObservableList<Teacher> listOfTeachers = FXCollections.observableArrayList();

	public void listOfTeachers() {

		Department economicDepartment = new Department("Economic Department", "Finavägen 2", 150000);

		Teacher teacher1 = new Teacher("Felix", "1", "Ulrikedalsvägen 12a", "Lecturer", 100, economicDepartment);
		listOfTeachers.add(teacher1);

		Department technologicalDepartment = new Department("Technological Department", "Coolavägen 23", 200000);

		Teacher teacher2 = new Teacher("Rosa", "2", "Ulrikedalsgatan 18a", "Associate Professor", 150,
				technologicalDepartment);
		listOfTeachers.add(teacher2);

		Department MathematicalDepartment = new Department("Mathematical Department", "Supervägen 21", 80000);

		Teacher teacher3 = new Teacher("Marcus", "3", "Lyckligagatan 32", "Professor", 150, MathematicalDepartment);
		listOfTeachers.add(teacher3);
	}

	// Methods

	public void creatTeacher(Teacher teacher) {
		this.listOfTeachers.add(teacher);
	}

	public void readTeacher() {

	}

	public void updateTeacher() {

	}

	public void deleteTeacher(Teacher teacher) {
		this.listOfTeachers.remove(teacher);
	}

}
