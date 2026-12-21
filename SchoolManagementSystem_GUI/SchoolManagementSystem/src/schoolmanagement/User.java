package schoolmanagement;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID=1L;
    private final String username;
    private final String password;
    public User(String username,String password){this.username=username;this.password=password;}
    public String getUsername(){return username;}
    public boolean matches(String value){return password.equals(value);}
}
