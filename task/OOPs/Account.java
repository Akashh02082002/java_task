
class Bankaccount extends Account{

    int balance;

    public Bankaccount(int accno, String name, int balance) {
        super(accno, name);
        this.balance = balance;
    }

    void dispaly() {
        super.dispaly();
        //  System.out.println(name);
        System.out.println("Bank Account balance is " + balance);
    }
   
}

class SavingsAccount extends Account {

    int balance;
    int interest;

    public SavingsAccount(int accno, String name, int balance, int interest) {
        super(accno, name);
        this.balance = balance;
        this.interest = interest;
    }

    void dispaly() {
        super.dispaly();
        System.out.println("Bank Account balance is " + balance + " and interest " + interest);
    }
}

public class Account {

    int accno;
    String name;

    public Account(int accno, String name) {
        this.accno = accno;
        this.name = name;
    }

    void dispaly() {
        System.out.println("Account holder name: " + name + " and the Account No " + accno);
    }

    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount(73738388,"akashh", 25000, 500);
        s.dispaly();
        Bankaccount b = new Bankaccount(73738388,"akashh", 25000);
        b.dispaly();
        // System.out.println(b.name);
        // System.out.println(b.accno);
        // System.out.println(b.balance);
      
    }
}
