package schoolmanagement;

import java.util.*;

public class AttendanceManager {
    private final Store<Attendance> store = new Store<>("attendance.dat");
    private final List<Attendance> records = store.load();
    public List<Attendance> all(){return Collections.unmodifiableList(records);}
    public boolean record(String studentId,String date,String status){
        if(find(studentId,date)!=null)return false;
        records.add(new Attendance(studentId,date,status));store.save(records);return true;
    }
    public Attendance find(String studentId,String date){
        return records.stream().filter(a->a.getStudentId().equalsIgnoreCase(studentId)&&a.getDate().equals(date)).findFirst().orElse(null);
    }
    public boolean update(String studentId,String date,String status){
        Attendance a=find(studentId,date);if(a==null)return false;a.setStatus(status);store.save(records);return true;
    }
    public long count(String studentId,String status){
        return records.stream().filter(a->a.getStudentId().equalsIgnoreCase(studentId)&&a.getStatus().equalsIgnoreCase(status)).count();
    }
    public long total(String studentId){
        return records.stream().filter(a->a.getStudentId().equalsIgnoreCase(studentId)).count();
    }
}
