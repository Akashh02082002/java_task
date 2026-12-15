class Payment{
    public void processpayment(double amount){
        System.out.println("Processing on Cash payment...");
        System.out.println("Paid: "+amount+ " via cash \n");
    }
    public void processpayment(double amount , String cardnumber, int cvv){
        System.out.println("Processing on card payment");
        System.out.println("Rs."+amount+" using card ending in "+cardnumber+"\n");
    }
    public void processpayment(double amount, String upiid){
        System.out.println("Processing on upi payment");
        System.out.println("Rs."+amount+" via upiid "+upiid+"\n");
    }
}

public class Payments {
    public static void main(String[] args) {
        Payment p = new Payment();
        p.processpayment(500.00);
        p.processpayment(500.00,"user@upi" );
        p.processpayment(510.00, "728272282829209929", 123);

    }
}