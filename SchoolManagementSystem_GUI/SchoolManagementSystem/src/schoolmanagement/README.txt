JAVA OOP SCHOOL MANAGEMENT SYSTEM
=================================

REQUIREMENTS
- Java JDK 17 or later
- NetBeans, IntelliJ IDEA, Eclipse, or terminal

PROJECT STRUCTURE
SchoolManagementSystem/
  src/schoolmanagement/   Java source files
  data/                   Automatically created saved data files

RUN IN NETBEANS
1. Create/open a Java project.
2. Copy the "schoolmanagement" folder into the project's source folder.
3. Ensure every .java file begins with: package schoolmanagement;
4. Run Main.java.

RUN FROM TERMINAL
Open a terminal in the SchoolManagementSystem folder and run:

  javac -d out src/schoolmanagement/*.java
  java -cp out schoolmanagement.Main

LOGIN
First run creates a default administrator:
  Username: admin
  Password: admin123

Change this default credential approach before using the program for real school data.
This is a classroom demonstration, not production-grade authentication.

FILE HANDLING
The Store<T> class uses ObjectOutputStream and ObjectInputStream.
The first successful save creates the data folder and files such as:
  students.dat, teachers.dat, attendance.dat, results.dat,
  fees.dat, classes.dat, subjects.dat, users.dat

Do not manually edit the .dat files. Keep the data folder with the program
when moving the project, otherwise saved records will not be available.

IMPORTANT PROJECT NOTES
- IDs are entered by the operator and should be kept consistent across modules.
- Attendance date format: YYYY-MM-DD.
- Attendance status: PRESENT, ABSENT, or LATE.
- Demonstration grade scale: A >= 80, B >= 70, C >= 60, D >= 50, else F.
  Replace this with the grading scale in your approved project report if different.
- Fee payments cannot be negative or exceed the outstanding balance.
- A class cannot be deleted while subjects are linked to it.
- The program uses Java object serialization for learning/demo purposes. Do not
  deserialize data files from untrusted sources.

TEAM FILE OWNERSHIP
Bilal Saeed: Main.java, InputHelper.java, integration
Misbah Aslam: Student.java, StudentManager.java
Muhammad Fayyaz: Teacher.java, TeacherManager.java
Nuvaira Abbasi: Attendance.java, AttendanceManager.java
Ushna Farrukh: ExamResult.java, ExamManager.java
Burair Ahmed: FeeRecord.java, FeeManager.java
Laiba Laique: SchoolClass.java, Subject.java, ClassSubjectManager.java
Abdul Haseeb: User.java, LoginManager.java, ReportManager.java
