package schoolmanagement;

public class ReportManager {
    private final StudentManager students;
    private final TeacherManager teachers;
    private final AttendanceManager attendance;
    private final ExamManager exams;
    private final FeeManager fees;
    private final ClassSubjectManager academics;

    public ReportManager(StudentManager s,TeacherManager t,AttendanceManager a,ExamManager e,FeeManager f,ClassSubjectManager c){
        students=s;teachers=t;attendance=a;exams=e;fees=f;academics=c;
    }
    public void summary(){
        System.out.println("\n===== SCHOOL SUMMARY =====");
        System.out.println("Students: "+students.all().size());
        System.out.println("Teachers: "+teachers.all().size());
        System.out.println("Classes: "+academics.classes().size());
        System.out.println("Subjects: "+academics.subjects().size());
        System.out.println("Attendance entries: "+attendance.all().size());
        System.out.println("Exam results: "+exams.all().size());
        double due=fees.all().stream().mapToDouble(FeeRecord::getBalance).sum();
        System.out.printf("Outstanding fees: %.2f%n",due);
    }
    public void studentReport(String id){
        Student s=students.find(id);
        if(s==null){System.out.println("Student not found.");return;}
        System.out.println("\n"+s);
        long total=attendance.total(id),present=attendance.count(id,"PRESENT");
        System.out.println("Attendance: "+present+"/"+total+(total==0?"":" ("+String.format("%.2f",present*100.0/total)+"%)"));
        System.out.println("Results:");
        for(ExamResult r:exams.all())if(r.getStudentId().equalsIgnoreCase(id))System.out.println(r);
        System.out.println("Fees:");
        for(FeeRecord f:fees.byStudent(id))System.out.println(f);
    }
}
