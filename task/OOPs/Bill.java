class Product{
    String cname;
    int billno;
    float price;

    public Product(String cname,int billno,  float  price) {
        this.cname = cname;
         System.out.println();
        this.billno = billno;
        this.price = price;
    }
    void productd(){
        System.err.println("Billno: "+billno+" and Customer name: "+cname+".");
        System.err.println("Final price: "+price);
    }
}
class ElectronicProduct extends Product{
    float tax;
    float dis;
    // float fprice;

    public ElectronicProduct(float tax, float dis, int billno,String cname, float price) {
        super( cname,billno, price);
        this.tax = tax;
        this.dis = dis;
        // this.fprice=fprice;
    }
    void billd(){
        super.productd();
        System.err.println("Tax: "+tax+" Discount: "+dis);
        float diss=(price*(dis/100));
        tax=(diss*(tax/100));
        float fprice=diss+tax;
        System.err.println("Final price: "+fprice);

    }
}
public class Bill {
    public static void main(String[] args) {
        ElectronicProduct e = new ElectronicProduct(4.5f, 20.0f, 1, "Akashh", 157.99f);
        e.billd();
    }
}