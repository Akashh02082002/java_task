abstract class Deposit{
     abstract void deposit();
     abstract void withdraw();
     abstract void ministatment();
}

class Deposits extends Deposit{
    int deposit;
    int balance;
    int withdraws;
    public Deposits(int balance,int deposit,int withdraws) {
        // super(balance);
        this.balance=balance;
        this.deposit = deposit;
        this.withdraws=withdraws;
    }

    void deposit(){
    //   System.out.println("Deposited : " + (balance+deposit));
    System.out.println("deposited is "+ (balance+deposit));
    }
    void withdraw(){
        System.out.println("withdraw: "+(balance-withdraws));
    }
    void ministatment(){
        System.out.println("balance: " + balance);
    }
}

public class Payment {
    public static void main(String[] args) {
        Deposits d = new Deposits(5000,2000,500);
        d.deposit();
        d.withdraw();
        d.ministatment();
    }
}