
package mp0_2nd;

public class Account {
    private String username;
    private String pin;
    private double balance = 0.00;
    
    Account(String name, String pin, double balance){
        this.username = name;
        this.pin = pin;
        this.balance = balance;
    }
    
    public String getUser(){
        return username;
    }
    
    public String getPin(){
        return pin;
    }
    
    public void setName(String name){
        username = name;
    }
    
    public double getBalance(){
        return balance;
    }
    
    public void setBalance(double bal){
        balance = bal;
    }
}

