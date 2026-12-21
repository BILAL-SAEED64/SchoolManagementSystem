package schoolmanagement;

public class Main {
    private static final StudentManager students=new StudentManager();
    private static final TeacherManager teachers=new TeacherManager();
    private static final AttendanceManager attendance=new AttendanceManager();
    private static final ExamManager exams=new ExamManager();
    private static final FeeManager fees=new FeeManager();
    private static final ClassSubjectManager academics=new ClassSubjectManager();
    private static final LoginManager login=new LoginManager();
    private static final ReportManager reports=new ReportManager(students,teachers,attendance,exams,fees,academics);

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("      SCHOOL MANAGEMENT SYSTEM");
        System.out.println("==================================");
        if(!loginScreen()) return;
        int choice;
        do {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Student Management");
            System.out.println("2. Teacher Management");
            System.out.println("3. Attendance Management");
            System.out.println("4. Examination & Results");
            System.out.println("5. Fee Management");
            System.out.println("6. Class & Subject Management");
            System.out.println("7. Reports");
            System.out.println("8. Logout / Exit");
            choice=InputHelper.integer("Choose: ",1,8);
            switch(choice){
                case 1 -> studentMenu();
                case 2 -> teacherMenu();
                case 3 -> attendanceMenu();
                case 4 -> examMenu();
                case 5 -> feeMenu();
                case 6 -> academicMenu();
                case 7 -> reportMenu();
                case 8 -> System.out.println("Logged out. Goodbye!");
            }
        } while(choice!=8);
    }

    private static boolean loginScreen(){
        for(int attempt=1;attempt<=3;attempt++){
            String u=InputHelper.required("Username: ");
            String p=InputHelper.required("Password: ");
            if(login.login(u,p)){System.out.println("Login successful.");return true;}
            System.out.println("Incorrect username/password. Attempts left: "+(3-attempt));
        }
        System.out.println("Too many failed attempts.");return false;
    }
    private static void studentMenu(){
        int c;
        do{
            System.out.println("\nSTUDENT: 1 Add  2 View all  3 Search  4 Update  5 Remove  6 Back");
            c=InputHelper.integer("Choose: ",1,6);
            switch(c){
                case 1 -> {String id=InputHelper.required("Student ID: ");String n=InputHelper.required("Name: ");
                    String phone=InputHelper.required("Contact: ");String cl=InputHelper.required("Class ID: ");
                    System.out.println(students.add(new Student(id,n,phone,cl))?"Student added.":"ID already exists.");}
                case 2 -> students.all().forEach(System.out::println);
                case 3 -> {Student s=students.find(InputHelper.required("Student ID: "));System.out.println(s==null?"Not found.":s);}
                case 4 -> {String id=InputHelper.required("Student ID to update: ");boolean b=students.update(id,
                    InputHelper.required("New name: "),InputHelper.required("New contact: "),InputHelper.required("New class ID: "));
                    System.out.println(b?"Updated.":"Student not found.");}
                case 5 -> System.out.println(students.remove(InputHelper.required("Student ID to remove: "))?"Removed.":"Not found.");
            }
        }while(c!=6);
    }
    private static void teacherMenu(){
        int c;
        do{
            System.out.println("\nTEACHER: 1 Add  2 View all  3 Search  4 Update  5 Remove  6 Back");
            c=InputHelper.integer("Choose: ",1,6);
            switch(c){
                case 1 -> {String id=InputHelper.required("Teacher ID: ");String n=InputHelper.required("Name: ");
                    String p=InputHelper.required("Contact: ");String sub=InputHelper.required("Assigned subject: ");
                    System.out.println(teachers.add(new Teacher(id,n,p,sub))?"Teacher added.":"ID already exists.");}
                case 2 -> teachers.all().forEach(System.out::println);
                case 3 -> {Teacher t=teachers.find(InputHelper.required("Teacher ID: "));System.out.println(t==null?"Not found.":t);}
                case 4 -> {String id=InputHelper.required("Teacher ID: ");System.out.println(teachers.update(id,
                    InputHelper.required("New name: "),InputHelper.required("New contact: "),InputHelper.required("New subject: "))?"Updated.":"Not found.");}
                case 5 -> System.out.println(teachers.remove(InputHelper.required("Teacher ID: "))?"Removed.":"Not found.");
            }
        }while(c!=6);
    }
    private static void attendanceMenu(){
        int c;
        do{
            System.out.println("\nATTENDANCE: 1 Record  2 View all  3 Update  4 Student summary  5 Back");
            c=InputHelper.integer("Choose: ",1,5);
            switch(c){
                case 1 -> {String id=InputHelper.required("Student ID: ");if(students.find(id)==null){System.out.println("Student does not exist.");break;}
                    String date=InputHelper.required("Date (YYYY-MM-DD): ");String status=statusInput();
                    System.out.println(attendance.record(id,date,status)?"Attendance saved.":"Already recorded for this date.");}
                case 2 -> attendance.all().forEach(System.out::println);
                case 3 -> {String id=InputHelper.required("Student ID: ");String date=InputHelper.required("Date (YYYY-MM-DD): ");
                    System.out.println(attendance.update(id,date,statusInput())?"Updated.":"Record not found.");}
                case 4 -> {String id=InputHelper.required("Student ID: ");long total=attendance.total(id),present=attendance.count(id,"PRESENT");
                    System.out.println("Present: "+present+" | Total: "+total+" | Percentage: "+(total==0?"N/A":String.format("%.2f%%",present*100.0/total)));}
            }
        }while(c!=5);
    }
    private static String statusInput(){
        int s=InputHelper.integer("Status 1 Present 2 Absent 3 Late: ",1,3);
        return s==1?"PRESENT":s==2?"ABSENT":"LATE";
    }
    private static void examMenu(){
        int c;
        do{
            System.out.println("\nEXAMS: 1 Add result  2 View all  3 Search student results  4 Update marks  5 Back");
            c=InputHelper.integer("Choose: ",1,5);
            switch(c){
                case 1 -> {String id=InputHelper.required("Student ID: ");if(students.find(id)==null){System.out.println("Student not found.");break;}
                    String exam=InputHelper.required("Exam name: ");String subject=InputHelper.required("Subject: ");
                    double max=InputHelper.decimal("Maximum marks: ",0.01);double marks=InputHelper.decimal("Marks obtained: ",0);
                    if(marks>max){System.out.println("Marks cannot exceed maximum marks.");break;}
                    System.out.println(exams.add(new ExamResult(id,subject,exam,marks,max))?"Result saved.":"This result already exists.");}
                case 2 -> exams.all().forEach(System.out::println);
                case 3 -> {String id=InputHelper.required("Student ID: ");for(ExamResult r:exams.all())if(r.getStudentId().equalsIgnoreCase(id))System.out.println(r);}
                case 4 -> {String id=InputHelper.required("Student ID: ");String e=InputHelper.required("Exam name: ");String s=InputHelper.required("Subject: ");
                    ExamResult old=exams.find(id,e,s);if(old==null)System.out.println("Result not found.");
                    else {double m=InputHelper.decimal("New marks (max "+old.getMaxMarks()+"): ",0);
                        System.out.println(m<=old.getMaxMarks()&&exams.update(id,e,s,m)?"Updated.":"Invalid marks.");}}
            }
        }while(c!=5);
    }
    private static void feeMenu(){
        int c;
        do{
            System.out.println("\nFEES: 1 Add fee  2 View all  3 View by student  4 Record payment  5 Back");
            c=InputHelper.integer("Choose: ",1,5);
            switch(c){
                case 1 -> {String id=InputHelper.required("Student ID: ");if(students.find(id)==null){System.out.println("Student not found.");break;}
                    String desc=InputHelper.required("Fee description: ");String due=InputHelper.required("Due date: ");
                    double total=InputHelper.decimal("Total amount: ",0.01);fees.add(new FeeRecord(id,desc,due,total,0));System.out.println("Fee created.");}
                case 2 -> fees.all().forEach(System.out::println);
                case 3 -> fees.byStudent(InputHelper.required("Student ID: ")).forEach(System.out::println);
                case 4 -> {String id=InputHelper.required("Student ID: ");java.util.List<FeeRecord> list=fees.byStudent(id);
                    if(list.isEmpty()){System.out.println("No fee records.");break;}
                    for(int i=0;i<list.size();i++)System.out.println((i+1)+". "+list.get(i));
                    int ix=InputHelper.integer("Select fee number: ",1,list.size())-1;
                    double amount=InputHelper.decimal("Payment amount: ",0.01);
                    System.out.println(fees.pay(fees.all().indexOf(list.get(ix)),amount)?"Payment saved.":"Payment exceeds remaining balance.");}
            }
        }while(c!=5);
    }
    private static void academicMenu(){
        int c;
        do{
            System.out.println("\nCLASS & SUBJECT: 1 Add class  2 View classes  3 Update class  4 Remove class  5 Add subject  6 View subjects  7 Remove subject  8 Back");
            c=InputHelper.integer("Choose: ",1,8);
            switch(c){
                case 1 -> System.out.println(academics.addClass(new SchoolClass(InputHelper.required("Class ID: "),InputHelper.required("Class name: "),InputHelper.required("Section: ")))?"Class added.":"Class ID exists.");
                case 2 -> academics.classes().forEach(System.out::println);
                case 3 -> {String id=InputHelper.required("Class ID: ");System.out.println(academics.updateClass(id,InputHelper.required("New name: "),InputHelper.required("New section: "))?"Updated.":"Not found.");}
                case 4 -> System.out.println(academics.removeClass(InputHelper.required("Class ID: "))?"Removed.":"Not found or subjects are still linked to this class.");
                case 5 -> {String id=InputHelper.required("Subject ID: ");String n=InputHelper.required("Subject name: ");String cl=InputHelper.required("Class ID: ");
                    if(academics.findClass(cl)==null)System.out.println("Class does not exist.");else System.out.println(academics.addSubject(new Subject(id,n,cl))?"Subject added.":"Subject ID exists.");}
                case 6 -> academics.subjects().forEach(System.out::println);
                case 7 -> System.out.println(academics.removeSubject(InputHelper.required("Subject ID: "))?"Removed.":"Not found.");
            }
        }while(c!=8);
    }
    private static void reportMenu(){
        int c;
        do{
            System.out.println("\nREPORTS: 1 School summary  2 Individual student report  3 Back");
            c=InputHelper.integer("Choose: ",1,3);
            if(c==1)reports.summary();
            if(c==2)reports.studentReport(InputHelper.required("Student ID: "));
        }while(c!=3);
    }
}
