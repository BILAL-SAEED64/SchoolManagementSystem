package schoolmanagement;

import java.util.*;

public class LoginManager {
    private final Store<User> store=new Store<>("users.dat");
    private final List<User> users=store.load();
    public LoginManager(){
        if(users.isEmpty()){
            users.add(new User("admin","admin123"));
            store.save(users);
        }
    }
    public boolean login(String username,String password){
        return users.stream().anyMatch(u->u.getUsername().equals(username)&&u.matches(password));
    }
}
