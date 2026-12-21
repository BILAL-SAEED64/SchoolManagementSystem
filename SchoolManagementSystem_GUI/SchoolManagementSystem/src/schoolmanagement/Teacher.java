package schoolmanagement;

import java.io.Serializable;

public class Teacher implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String name, contact, subject;
    public Teacher(String id, String name, String contact, String subject) {
        this.id=id; this.name=name; this.contact=contact; this.subject=subject;
    }
    public String getId(){return id;}
    public String getName(){return name;}
    public String getContact(){return contact;}
    public String getSubject(){return subject;}
    public void setName(String v){name=v;}
    public void setContact(String v){contact=v;}
    public void setSubject(String v){subject=v;}
    @Override public String toString(){return "ID: "+id+" | Name: "+name+" | Contact: "+contact+" | Subject: "+subject;}
}
