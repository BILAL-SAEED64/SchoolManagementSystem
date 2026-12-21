School Management System:-

A Java OOP group project for managing school records. It has a Swing desktop interface and a console interface, and saves data to local files.

Features:-

- Students and teachers: add, view, update and remove
- Attendance: record and update (PRESENT, ABSENT, LATE)
- Exams: record marks, with percentage and grade
- Fees: create fee records and take payments
- Classes and subjects
- School summary and individual student reports

Requirements:-

- JDK 21 for NetBeans (the project is configured for Java 21)
- JDK 17 or later is enough for the terminal commands with `javac`
- Apache NetBeans (optional)

No external libraries or database are needed.

Project structure:-

```
SchoolManagementSystem_GUI/
├── SchoolManagementSystem/src/schoolmanagement/   Java source files
├── data/                                          Saved records (.dat)
├── nbproject/                                     NetBeans settings
├── build.xml                                      NetBeans build script
└── manifest.mf
```

Setup:-

Extract the ZIP file. Keep the folder structure as it is.

## Run in NetBeans

1. Choose **File > Open Project** and select `SchoolManagementSystem_GUI`.
2. Choose **Run > Clean and Build Project**.
3. Press **F6** to run. This opens the graphical interface.

To run the console version, right-click `Main.java` and choose **Run File**.

Run from a terminal

Open a terminal in the `SchoolManagementSystem_GUI` folder (the one containing `build.xml`), then compile:

```bash
javac -d out SchoolManagementSystem/src/schoolmanagement/*.java
```

Run the graphical version:

```bash
java -cp out schoolmanagement.SchoolManagementGUI
```

Or run the console version:

```bash
java -cp out schoolmanagement.Main
```

Login

| Username | Password   |
|----------|------------|
| `admin`  | `admin123` |

This account is created automatically if no users are saved.
Suggested order for entering data

1. Add classes, then subjects (a subject needs an existing class).
2. Add students and teachers.
3. Add attendance, exam results and fees (each needs an existing student ID).

Data storage

Records are saved in the `data` folder using Java object serialization. The included files contain sample data.

- The `data` folder is found relative to where you run the program. If your records seem to be missing, check that you started it from `SchoolManagementSystem_GUI`.
- Do not edit `.dat` files by hand.
- To start fresh, back up the `data` folder, then delete the `.dat` files.
Notes and limitations

- Enter dates as `YYYY-MM-DD`. The program does not check the format.
- Grades: A ≥ 80, B ≥ 70, C ≥ 60, D ≥ 50, otherwise F.
- A class cannot be deleted while subjects are linked to it.
- Passwords are stored without encryption. This is a classroom project and is not suitable for real school daTroubleshooting

| Problem | Fix |
|---------|-----|
| `javac` is not recognized | Install a JDK and add its `bin` folder to your PATH. |
| NetBeans reports an unsupported Java version | Install JDK 21 and select it in the project's properties. |
| Login fails or saved records are missing | Run from the `SchoolManagementSystem_GUI` folder. |

Team

| Member | Files |
|--------|-------|
| Bilal Saeed | `Main.java`, `InputHelper.java`, integration |
| Misbah Aslam | `Student.java`, `StudentManager.java` |
| Muhammad Fayyaz | `Teacher.java`, `TeacherManager.java` |
| Nuvaira Abbasi | `Attendance.java`, `AttendanceManager.java` |
| Ushna Farrukh | `ExamResult.java`, `ExamManager.java` |
| Burair Ahmed | `FeeRecord.java`, `FeeManager.java` |
| Laiba Laique | `SchoolClass.java`, `Subject.java`, `ClassSubjectManager.java` |
| Abdul Haseeb | `User.java`, `LoginManager.java`, `ReportManager.java` |

