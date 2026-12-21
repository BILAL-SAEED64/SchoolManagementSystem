package schoolmanagement;

import java.util.*;

public class TeacherManager {
    private final Store<Teacher> store = new Store<>("teachers.dat");
    private final List<Teacher> teachers = store.load();
    public List<Teacher> all(){return Collections.unmodifiableList(teachers);}
    public Teacher find(String id){return teachers.stream().filter(t->t.getId().equalsIgnoreCase(id)).findFirst().orElse(null);}
    public boolean add(Teacher t){if(find(t.getId())!=null)return false;teachers.add(t);store.save(teachers);return true;}
    public boolean update(String id,String name,String contact,String subject){
        Teacher t=find(id);if(t==null)return false;t.setName(name);t.setContact(contact);t.setSubject(subject);store.save(teachers);return true;
    }
    public boolean remove(String id){boolean b=teachers.removeIf(t->t.getId().equalsIgnoreCase(id));if(b)store.save(teachers);return b;}
}
