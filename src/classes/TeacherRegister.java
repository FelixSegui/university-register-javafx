package classes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TeacherRegister {
	private ObservableList<Teacher> listOfTeachers = FXCollections.observableArrayList();

	// Getters

	public ObservableList<Teacher> getListOfTeachers() {
		return listOfTeachers;
	}

	// Methods

	public void addTeacher(Teacher teacher) {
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

	public void updateTeacher(String name, String employeeID, String address, String title, Department department, double teacherHourlySalaryAsDouble) {

		Teacher teacher = findTeacherByEmployeeID(employeeID);
		teacher.setName(name);
		teacher.setAddress(address);
		teacher.setTitle(title);
		teacher.setDepartment(department);
		teacher.setHourlySalary(teacherHourlySalaryAsDouble);

	}
	
	private String generateEmployeeID() {
		String generatedEmployeeID = " ";
		int min = 1000;
		int max = 9999;
		boolean exist = true;
		while (exist == true) {
			int x = (int) (Math.random() * ((max - min) + 1)) + min;
			generatedEmployeeID = "S" + x;
			if(findTeacherByEmployeeID(generatedEmployeeID)==null) {
				exist=false;
			}
		}
		return generatedEmployeeID;
	}

}
