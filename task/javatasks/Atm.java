import java.util.*;
public class Atm {
    int amo,acc;
    // String 
    public void registeration(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name: ");
        String name = sc.nextLine();
        System.out.println("Enter the Account No: ");
        int acc=sc.nextInt();
        System.out.println("Enter the Amount: ");
        int amo=sc.nextInt();
        // String[] names = new String[n];
        // int[] accs = new int[m];
        // int[] ams = new int[o];
        // names[n++]=name;
        // accs[m++]=acc;
        // ams[o++]=amo; 
    }
    public void balances(){
        // int am
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Atm atm = new Atm();
        while(true){
            System.out.println("ATM Machine");
            System.err.println("1.Registeration");
            System.err.println("2.Balance");
            System.err.println("3.Withdraw");
            System.err.println("4.Pin change/updation");
            System.err.println("5.Exit");

            int choice = sc.nextInt();
            if(choice==1){
                atm.registeration();
            }
            else if(choice==2){
                atm.balances();
            }
            else if(choice==5){
                System.out.println("Thank you for visiting");
                break;
            }
        }
    }
}