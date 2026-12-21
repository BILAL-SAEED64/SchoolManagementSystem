package schoolmanagement;

import java.io.Serializable;

public class Attendance implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String studentId, date;
    private String status;
    public Attendance(String studentId,String date,String status){this.studentId=studentId;this.date=date;this.status=status;}
    public String getStudentId(){return studentId;}
    public String getDate(){return date;}
    public String getStatus(){return status;}
    public void setStatus(String v){status=v;}
    @Override public String toString(){return "Student: "+studentId+" | Date: "+date+" | Status: "+status;}
}
