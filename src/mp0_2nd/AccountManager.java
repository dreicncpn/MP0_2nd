
package mp0_2nd;

import java.util.ArrayList;
import javax.swing.JOptionPane;


public class AccountManager {
    
    private Account acc1 = new Account("Drei", "9246", 0.00);
    private ArrayList<Transaction> history = new ArrayList<>();
    
    public boolean deposit(double depo){
        
        if(depo<500){
            return false;
        }
        acc1.setBalance(acc1.getBalance() + depo);
        
        if(history.size() == 5){
                history.remove(0);
                history.add(4, new Transaction("Deposited: " + depo + " | " + "Balance: " + acc1.getBalance()));
            }else{
                history.add(new Transaction("Deposited: " + depo + " | " + "Balance: " + acc1.getBalance()));
            }
        return true;
    }
    
    public int withdraw(double with){
        
        if(with<1000){
            return 1;
        }else if(with>acc1.getBalance()){
            return 2;
        }else{
            
            acc1.setBalance(acc1.getBalance() - with);
            
            if(history.size() == 5){
                history.remove(0);
                history.add(4, new Transaction("Withdrawed: " + with + " | " + "Balance: " + acc1.getBalance()));
            }else{
                history.add(new Transaction("Withdrawed: " + with + " | " + "Balance: " + acc1.getBalance()));
            }
            return 3;
        }
    }
    
    public boolean checkLogin(String user, String pin){
    
        if(acc1.getUser().equals(user) && acc1.getPin().equals(pin)){
            return true;
        }
        return false;
    }
    
    public Account getAcc(){
        return acc1;
    }
    
    public ArrayList<Transaction> getHistory(){
        return history;
    }
    
}
