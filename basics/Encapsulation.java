package basics;

class Bank{
    int balance;
    String accountType;

    public Bank(int _balance){
        balance = _balance;
        accountType = "Saving";
    }

    public Bank(int balance, String accountType){
        this.balance = balance;
        this.accountType = accountType;
    }

    public void setBalance(int balance){
        this.balance = balance;
    }

    public int getBalance(){
        return balance;
    }
    // here also in real time, everyone cant see the balance, some logic will be added like only admin, or user can see the balance, so we will make this private and create a getter function to get the balance
    // getter and setter are encapsulation, so that we can control the access of the variables, and also we can add some logic in the getter and setter functions

    public void printBalance(){
        System.out.println("Balance: " + balance + " AccountType: " + accountType );
    }
}

public class Encapsulation {
    public static void main(String[] args){

        Bank b1 = new Bank(300); //call of parametrized contructor, when we want default values, but based on the requirement
        b1.printBalance();
        b1.setBalance(0);
        b1.printBalance();
        //in real time ,if we want to change the balance, we send some password or some key, so that only authorized person can change the balance


        // b1.balance = 0;
        //b1.printBalance(); // this is dangerious as anyone and make your balace 0, so these variables are defined as private

        //so how to change the value now, so we have getter and setter
    }

}
