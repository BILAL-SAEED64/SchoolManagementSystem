package schoolmanagement;

import java.util.*;

public class FeeManager {
    private final Store<FeeRecord> store = new Store<>("fees.dat");
    private final List<FeeRecord> fees = store.load();
    public List<FeeRecord> all(){return Collections.unmodifiableList(fees);}
    public boolean add(FeeRecord f){fees.add(f);store.save(fees);return true;}
    public List<FeeRecord> byStudent(String id){
        List<FeeRecord> out=new ArrayList<>();
        for(FeeRecord f:fees)if(f.getStudentId().equalsIgnoreCase(id))out.add(f);
        return out;
    }
    public boolean pay(int index,double amount){
        if(index<0||index>=fees.size())return false;
        FeeRecord f=fees.get(index);if(!f.addPayment(amount))return false;store.save(fees);return true;
    }
}
