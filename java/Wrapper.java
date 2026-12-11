// a wrapper class is that converted primitive data type into a object. 
// Primitive datatype is a wrapper class
public class Wrapper {
    public static void main(String[] args) {
        int a=10;
        Integer p=Integer.valueOf(a);
        System.out.println(a+":"+p);
        int b=p.intValue();
        System.out.println(b);
        int c=50;
        Integer d=c; //autoboxing
        int e=d;  // autounboxing
        String s="123";
        int z=Integer.parseInt(s);
        System.out.println(z);
    }
}