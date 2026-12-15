
class Calci{

    int Calculation(int a,int b,int c){
        return a+b+c;
    }
    int Calculation(int a,int b){
        return a-b;
    }
    double Calculation(double a,double b,double c){
        return a*b*c;
    }
}
public  class Calculator {
    public static void main(String[] args) {

        Calci c = new Calci();

        System.out.println(c.Calculation(54, 24));
        System.out.println(c.Calculation(14, 41, 12));
        System.out.println(c.Calculation(12.5, 11.1, 9.5));
        
    }
}