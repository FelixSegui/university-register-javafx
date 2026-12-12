# University Register – Courses, Teachers & Departments (JavaFX)

A desktop application for the fictional **Contoso University** to manage departments, courses and teachers: who teaches what, how many hours, and what it costs. Built in Java with JavaFX, using an object-oriented domain model with register classes and in-memory data.

Group project in the course SYSA21 (Software Development) at Lund University (autumn 2022), three students.

## Features

- **Departments:** create and edit departments with a budget, and see each department's courses and total teaching cost
- **Courses:** create and edit courses with course code, name, credits and level
- **Teachers:** create and edit teachers with automatically generated employee IDs and hourly salaries
- **Teachers at course:** assign and remove teachers on a course, and edit their teaching hours
- **Statistics:** for example, median hourly salary and cost per department
- Input validation with clear messages, such as for non-numeric values

## Architecture

```
src
├── application/
│   ├── Main.java              JavaFX entry point
│   ├── ApplicationCode.fxml   UI: one tab per area (home, departments, courses, teachers, teachers at course)
│   ├── OpenController.java    Controller: UI events, validation, calculations
│   └── *.css                  Styling
└── classes/
    ├── Department, Course, Teacher             Domain model
    └── DepartmentRegister, CourseRegister,     Registers that hold and look up objects
        TeacherRegister
```

**Tech:** Java, JavaFX (FXML, CSS), Eclipse with e(fx)clipse.

## My contribution

I made 97 of the 170 commits, the most in the team. My main areas:

- The **teachers-at-course** tab: assigning teachers and editing teaching hours
- **Cost calculations** per department and the **median hourly salary**
- Employee ID generation, moved into the `Teacher` class
- Layout work on the teacher and department tabs, plus exception handling

Written by hand in 2022, essentially without AI assistance.

## Running it locally

1. Install a **JDK (17 or newer)** and download the **JavaFX SDK**.
2. Import the project into Eclipse or IntelliJ and add the JavaFX SDK `lib` folder as a library.
3. Run `application.Main` with the VM options
   `--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml`
