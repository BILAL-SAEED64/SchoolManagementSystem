package schoolmanagement;

import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String name, contact, classId;

    public Student(String id, String name, String contact, String classId) {
        this.id = id; this.name = name; this.contact = contact; this.classId = classId;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getContact() { return contact; }
    public String getClassId() { return classId; }
    public void setName(String v) { name = v; }
    public void setContact(String v) { contact = v; }
    public void setClassId(String v) { classId = v; }
    @Override public String toString() {
        return "ID: " + id + " | Name: " + name + " | Contact: " + contact + " | Class: " + classId;
    }
}
