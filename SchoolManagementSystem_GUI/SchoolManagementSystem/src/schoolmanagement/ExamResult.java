package schoolmanagement;

import java.io.Serializable;

public class ExamResult implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String studentId, subject, examName;
    private double marks, maxMarks;
    public ExamResult(String studentId,String subject,String examName,double marks,double maxMarks){
        this.studentId=studentId;this.subject=subject;this.examName=examName;this.marks=marks;this.maxMarks=maxMarks;
    }
    public String getStudentId(){return studentId;}
    public String getSubject(){return subject;}
    public String getExamName(){return examName;}
    public double getMarks(){return marks;}
    public double getMaxMarks(){return maxMarks;}
    public void setMarks(double v){marks=v;}
    public double percentage(){return maxMarks==0?0:marks/maxMarks*100;}
    public String grade(){
        double p=percentage();
        if(p>=80)return "A"; if(p>=70)return "B"; if(p>=60)return "C"; if(p>=50)return "D"; return "F";
    }
    @Override public String toString(){
        return "Student: "+studentId+" | Exam: "+examName+" | Subject: "+subject+" | Marks: "+marks+"/"+maxMarks+
               " | Percentage: "+String.format("%.2f",percentage())+"% | Grade: "+grade();
    }
}
