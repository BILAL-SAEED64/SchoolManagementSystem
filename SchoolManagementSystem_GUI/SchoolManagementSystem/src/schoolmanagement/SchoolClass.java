package schoolmanagement;

import java.io.Serializable;

public class SchoolClass implements Serializable {
    private static final long serialVersionUID=1L;
    private final String id;
    private String name, section;
    public SchoolClass(String id,String name,String section){this.id=id;this.name=name;this.section=section;}
    public String getId(){return id;}
    public String getName(){return name;}
    public String getSection(){return section;}
    public void setName(String v){name=v;}
    public void setSection(String v){section=v;}
    @Override public String toString(){return "Class ID: "+id+" | "+name+" | Section: "+section;}
}
