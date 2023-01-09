package classes;

import java.util.ArrayList;
import java.util.Arrays;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TeacherRegister {
	private ObservableList<Teacher> listOfTeachers = FXCollections.observableArrayList();

	// Getters

	public ObservableList<Teacher> getListOfTeachers() {
		return listOfTeachers;
	}

	// Methods



	
	//Denna under behövs kanske inte?

//Add teacher with employeeID
	public void addTeacher(Teacher teacher) throws IllegalArgumentException {
		if(listOfTeachers.contains(teacher.getEmployeeID())) {
			throw new IllegalArgumentException("employeeID already exists");
		}
		
		listOfTeachers.add(teacher);
	}

	public void removeTeacher(Teacher teacher) {
		this.listOfTeachers.remove(teacher);
	}

	public Teacher findTeacherByEmployeeID(String employeeID) {
		for (Teacher tmpTeacher : listOfTeachers) {
			if (tmpTeacher.getEmployeeID().equals(employeeID)) {
				return tmpTeacher;
			}
		}

		return null;
	}

	public void updateTeacher(String name, String address, String title, String employeeID, Department department, int teacherHourlySalaryAsInt) {

		Teacher teacher = findTeacherByEmployeeID(employeeID);
		teacher.setName(name);
		teacher.setAddress(address);
		teacher.setTitle(title);
		teacher.setDepartment(department);
		teacher.setHourlySalary(teacherHourlySalaryAsInt);

	}

}
