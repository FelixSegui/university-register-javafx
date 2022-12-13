package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TeacherRegister {
	private ObservableList<Teacher> listOfTeachers = FXCollections.observableArrayList();

	public void listOfTeachers() {
		
		listOfTeachers.add(new Teacher("Felix", "1", "Ulrikedalsvägen 12a", "Lecturer", 100, economicDepartment));
		listOfTeachers.add(new Teacher("Rosa", "2", "Ulrikedalsgatan 18a", "Associate Professor", 150, "Second cycle"));
		listOfTeachers.add(new Teacher("Marcus", "3", "Lyckligagatan 32", "Professor", 200));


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
