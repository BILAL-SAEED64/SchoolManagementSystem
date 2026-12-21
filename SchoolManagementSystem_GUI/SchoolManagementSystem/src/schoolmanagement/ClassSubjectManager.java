package schoolmanagement;

import java.util.*;

public class ClassSubjectManager {
    private final Store<SchoolClass> classStore=new Store<>("classes.dat");
    private final Store<Subject> subjectStore=new Store<>("subjects.dat");
    private final List<SchoolClass> classes=classStore.load();
    private final List<Subject> subjects=subjectStore.load();
    public List<SchoolClass> classes(){return Collections.unmodifiableList(classes);}
    public List<Subject> subjects(){return Collections.unmodifiableList(subjects);}
    public SchoolClass findClass(String id){return classes.stream().filter(c->c.getId().equalsIgnoreCase(id)).findFirst().orElse(null);}
    public boolean addClass(SchoolClass c){if(findClass(c.getId())!=null)return false;classes.add(c);classStore.save(classes);return true;}
    public boolean updateClass(String id,String name,String section){
        SchoolClass c=findClass(id);if(c==null)return false;c.setName(name);c.setSection(section);classStore.save(classes);return true;
    }
    public boolean removeClass(String id){
        if(subjects.stream().anyMatch(s->s.getClassId().equalsIgnoreCase(id)))return false;
        boolean b=classes.removeIf(c->c.getId().equalsIgnoreCase(id));if(b)classStore.save(classes);return b;
    }
    public boolean addSubject(Subject s){
        if(subjects.stream().anyMatch(x->x.getId().equalsIgnoreCase(s.getId())))return false;
        subjects.add(s);subjectStore.save(subjects);return true;
    }
    public boolean removeSubject(String id){
        boolean b=subjects.removeIf(s->s.getId().equalsIgnoreCase(id));if(b)subjectStore.save(subjects);return b;
    }
}
