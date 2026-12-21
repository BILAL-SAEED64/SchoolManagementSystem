package schoolmanagement;

import java.io.Serializable;

public class Subject implements Serializable {
    private static final long serialVersionUID=1L;
    private final String id;
    private String name, classId;
    public Subject(String id,String name,String classId){this.id=id;this.name=name;this.classId=classId;}
    public String getId(){return id;}
    public String getName(){return name;}
    public String getClassId(){return classId;}
    public void setName(String v){name=v;}
    public void setClassId(String v){classId=v;}
    @Override public String toString(){return "Subject ID: "+id+" | "+name+" | Class ID: "+classId;}
}
