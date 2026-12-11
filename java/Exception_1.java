
import java.util.*;
import java.lang.Exception;

class Invalidageexception extends Exception {

    public Invalidageexception(String msg) {
        super(msg);
    }

}

public class Exception_1   {

    public static void main(String[] args) throws Invalidageexception {
        try {
            int a = 10;
            int b = 2;
            int c = a / b;
            System.out.println(c);
            int arr[] = {23, 12, 34};
            System.out.println(arr[1]);
            int age = 19;
            if (age > 18) {
                System.out.println("can vote");
            } else {
                throw new Invalidageexception("age should be above 18");
            }
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        catch(Invalidageexception e){
            System.out.println(e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("Something went wrong!");
        }
        finally{
            System.out.println("loop is comp");
        }

    }

}
