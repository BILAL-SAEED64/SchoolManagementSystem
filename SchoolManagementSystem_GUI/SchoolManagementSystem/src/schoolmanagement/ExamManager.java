package schoolmanagement;

import java.util.*;

public class ExamManager {
    private final Store<ExamResult> store = new Store<>("results.dat");
    private final List<ExamResult> results = store.load();
    public List<ExamResult> all(){return Collections.unmodifiableList(results);}
    public boolean add(ExamResult r){
        if(find(r.getStudentId(),r.getExamName(),r.getSubject())!=null)return false;
        results.add(r);store.save(results);return true;
    }
    public ExamResult find(String studentId,String exam,String subject){
        return results.stream().filter(r->r.getStudentId().equalsIgnoreCase(studentId)&&
            r.getExamName().equalsIgnoreCase(exam)&&r.getSubject().equalsIgnoreCase(subject)).findFirst().orElse(null);
    }
    public boolean update(String studentId,String exam,String subject,double marks){
        ExamResult r=find(studentId,exam,subject);if(r==null)return false;r.setMarks(marks);store.save(results);return true;
    }
}
