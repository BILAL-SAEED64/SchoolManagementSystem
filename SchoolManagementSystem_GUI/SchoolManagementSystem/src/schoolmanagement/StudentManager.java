package schoolmanagement;

import java.util.*;

public class StudentManager {
    private final Store<Student> store = new Store<>("students.dat");
    private final List<Student> students = store.load();

    public List<Student> all() { return Collections.unmodifiableList(students); }
    public Student find(String id) {
        return students.stream().filter(s -> s.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }
    public boolean add(Student s) {
        if (find(s.getId()) != null) return false;
        students.add(s); store.save(students); return true;
    }
    public boolean update(String id, String name, String contact, String classId) {
        Student s = find(id); if (s == null) return false;
        s.setName(name); s.setContact(contact); s.setClassId(classId); store.save(students); return true;
    }
    public boolean remove(String id) {
        boolean changed = students.removeIf(s -> s.getId().equalsIgnoreCase(id));
        if (changed) store.save(students); return changed;
    }
}
