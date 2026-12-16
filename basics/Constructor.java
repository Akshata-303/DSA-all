package basics;

class Bank1{
    private int balance;
    private String accountType;
    //this is default constructor which is called when object is created
    //here you have overwritten the default constructor and initialized the balance to 100
//    public Bank(){ // if we comment this then value of balance will be 0
//        balance = 100;
//    }

    //parametrizied constructor
    public Bank1(int _balance){
        balance = _balance;
        accountType = "Saving";
    }

//    public Bank(int _balance, String _accountType){
//        balance = _balance;
//        accountType = _accountType;
//    }
    // below is just the other way to write parametrized constructure
        public Bank1(int balance, String accountType){
            this.balance = balance;
            this.accountType = accountType;
        }

    public void printBalance(){
        System.out.println("Balance: " + balance + " AccountType: " + accountType );
    }
}

public class Constructor {
    public static void main(String[] args){
//        Bank b1 = new Bank(); //call of constructor when object is created
//        b1.printBalance();

        Bank1 b1 = new Bank1(300); //call of parametrized contructor, when we want default values, but based on the requirement
        b1.printBalance();
        // eg: when you open bank in banglore you get default 100 rs, and in kolkata you get 1000

        Bank1 k1 = new Bank1(1000);
        k1.printBalance();

        Bank1 k2 = new Bank1(2000, "Current");
        k2.printBalance();

    }

}
